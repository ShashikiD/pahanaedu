package com.pahanabilling.service.impl;

import com.pahanabilling.dao.BillDao;
import com.pahanabilling.dao.impl.BillDaoImpl;
import com.pahanabilling.model.Bill;
import com.pahanabilling.model.Customer;
import com.pahanabilling.service.BillingService;
import com.pahanabilling.service.impl.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class BillingServiceImpl implements BillingService {

    private final BillDao billDao = new BillDaoImpl();

    // ---------- Tariff & Calculation ----------

    @Override
    public BigDecimal calculate(int units) {
        List<TariffSlab> slabs = loadTariffs(StoragePaths.TARIFFS);
        if (slabs.isEmpty()) {
            // fallback default slabs
            slabs = List.of(
                new TariffSlab(0, 100, new BigDecimal("15")),
                new TariffSlab(101, 200, new BigDecimal("20")),
                new TariffSlab(201, Integer.MAX_VALUE, new BigDecimal("25"))
            );
        }

        int remaining = Math.max(units, 0);
        BigDecimal total = BigDecimal.ZERO;

        for (TariffSlab s : slabs) {
            if (units < s.min) continue;
            int bandStart = Math.max(s.min, 0);
            int band = Math.min(remaining, s.max - bandStart + 1);
            if (band <= 0) continue;

            total = total.add(s.rate.multiply(BigDecimal.valueOf(band)));
            remaining -= band;
            if (remaining <= 0) break;
        }
        return total;
    }

    private static class TariffSlab {
        final int min, max;
        final BigDecimal rate;
        TariffSlab(int min, int max, BigDecimal rate) {
            this.min = min; this.max = max; this.rate = rate;
        }
    }

    /** Read tariffs CSV WITHOUT CsvIO: lines like "min,max,rate" (header optional) */
    private static List<TariffSlab> loadTariffs(Path csvPath) {
        List<TariffSlab> out = new ArrayList<>();
        try {
            if (csvPath == null) return out;
            if (!Files.exists(csvPath)) return out;
            List<String> lines = Files.readAllLines(csvPath, StandardCharsets.UTF_8);
            for (String line : lines) {
                if (line == null) continue;
                String t = line.trim();
                if (t.isEmpty()) continue;
                if (t.toLowerCase().startsWith("min")) continue; // skip header

                String[] parts = t.split("\\s*,\\s*");
                if (parts.length < 3) continue;

                int min = Integer.parseInt(parts[0]);
                int max = Integer.parseInt(parts[1]);
                BigDecimal rate = new BigDecimal(parts[2]);
                out.add(new TariffSlab(min, max, rate));
            }
        } catch (Exception ignore) {
            // silently fallback to default slabs in calculate()
        }
        return out;
    }

    // ---------- Bill ID & Export ----------

    @Override
    public String generateBillId(String accountNo) {
        String ts = DateTimeFormatter.ofPattern("yyyyMMddHHmmss").format(LocalDateTime.now());
        String acc = (accountNo == null) ? "ACC" : accountNo.replaceAll("[^A-Za-z0-9]", "");
        return acc + "-" + ts;
    }

    @Override
    public synchronized void saveBill(Bill bill) {
        billDao.save(bill); // DB persistence
    }

    @Override
    public void exportBillText(Bill bill, Customer customer) {
        // Write a human-readable .txt copy of the bill, but do not fail the flow if it breaks
        try {
            // Ensure ./bills exists (relative to the working directory)
            java.nio.file.Path dir = StoragePaths.BILLS_DIR;
            java.nio.file.Files.createDirectories(dir);

            String fileName = bill.getBillId() + "-" + bill.getCustomerAccountNo() + ".txt";
            java.nio.file.Path out = dir.resolve(fileName);

            java.time.format.DateTimeFormatter fmt = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            String content =
                    "Pahana Edu — Bill\n" +
                    "------------------------------------\n" +
                    "Bill ID   : " + bill.getBillId() + "\n" +
                    "Account   : " + bill.getCustomerAccountNo() + "\n" +
                    "Customer  : " + customer.getFullName() + "\n" +
                    "Units     : " + bill.getUnits() + "\n" +
                    "Total     : " + bill.getTotalAmount() + "\n" +
                    "Created   : " + bill.getCreatedAt().format(fmt) + "\n" +
                    "------------------------------------\n";

            java.nio.file.Files.writeString(
                    out,
                    content,
                    java.nio.charset.StandardCharsets.UTF_8,
                    java.nio.file.StandardOpenOption.CREATE,
                    java.nio.file.StandardOpenOption.TRUNCATE_EXISTING
            );
        } catch (Exception e) {
            // Don't break bill generation if exporting fails
            System.err.println("WARN: Could not export bill text: " + e.getMessage());
        }
    }


    @Override
    public synchronized List<Bill> listAll() {
        return billDao.listAll();
    }
}

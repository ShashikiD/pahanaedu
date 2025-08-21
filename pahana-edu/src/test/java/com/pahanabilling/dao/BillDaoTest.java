package com.pahanabilling.dao;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.pahanabilling.dao.impl.BillDaoImpl;
import com.pahanabilling.dao.impl.CustomerDaoImpl;
import com.pahanabilling.model.Bill;
import com.pahanabilling.model.Customer;

public class BillDaoTest {

    private final BillDao billDao = new BillDaoImpl();
    private final CustomerDao customerDao = new CustomerDaoImpl();

    private static String acc()   { return "C" + UUID.randomUUID().toString().substring(0, 8); }
    private static String billId(){ return "B" + UUID.randomUUID().toString().replace("-", ""); }

    @Test
    @DisplayName("Bill: save → listAll (requires existing Customer FK)")
    void saveAndList() {
        // Prepare FK target: customer must exist
        String accountNo = acc();
        Customer c = new Customer(0, accountNo, "Kasun Silva", "Kandy", "0770000000", 100);
        int cid = customerDao.create(c);
        assertTrue(cid > 0, "customer create should return id");

        // Save a bill
        Bill b = new Bill();
        b.setBillId(billId());
        b.setCustomerAccountNo(accountNo);
        b.setUnits(100);
        b.setTotalAmount(new BigDecimal("1234.50"));
        b.setCreatedAt(LocalDateTime.now());
        billDao.save(b);

        // Verify it’s there
        List<Bill> all = billDao.listAll();
        assertFalse(all.isEmpty(), "bill list should not be empty");
        Bill first = all.get(0);
        assertEquals(accountNo, first.getCustomerAccountNo());
        assertEquals(new BigDecimal("1234.50"), first.getTotalAmount());
        assertTrue(first.getUnits() > 0);
        assertNotNull(first.getCreatedAt());
    }
}

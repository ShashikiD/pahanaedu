package com.pahanabilling.controller;

import com.pahanabilling.model.Bill;
import com.pahanabilling.model.Customer;
import com.pahanabilling.service.BillingService;
import com.pahanabilling.service.CustomerService;
import com.pahanabilling.service.impl.BillingServiceImpl;
import com.pahanabilling.service.impl.CustomerServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@WebServlet("/billing/generate")
public class GenerateBillController extends HttpServlet {
    private final CustomerService customerService = new CustomerServiceImpl();
    private final BillingService billingService = new BillingServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String accountNo = req.getParameter("accountNo");
        String unitsStr = req.getParameter("units");

        Optional<Customer> oc = customerService.findByAccount(accountNo);
        if (oc.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/billing?error=notfound");
            return;
        }

        try {
            int units = (unitsStr == null || unitsStr.isBlank())
                    ? oc.get().getUnits()
                    : Integer.parseInt(unitsStr.trim());

            BigDecimal total = billingService.calculate(units);
            String billId = billingService.generateBillId(accountNo);

            Bill bill = new Bill.Builder()
                    .id(billId)
                    .account(accountNo)
                    .units(units)
                    .total(total)
                    .at(LocalDateTime.now())
                    .build();

            billingService.saveBill(bill);
            try {
                billingService.exportBillText(bill, oc.get());
            } catch (RuntimeException ex) {
                // surface a soft warning on the page if you like
                req.setAttribute("exportWarning", "Bill saved, but failed to write the .txt copy: " + ex.getMessage());
            }


            req.setAttribute("customer", oc.get());
            req.setAttribute("bill", bill);
            req.getRequestDispatcher("/billSuccess.jsp").forward(req, resp);
        } catch (Exception ex) {
            resp.sendRedirect(req.getContextPath() + "/billing?error=1");
        }
    }
}

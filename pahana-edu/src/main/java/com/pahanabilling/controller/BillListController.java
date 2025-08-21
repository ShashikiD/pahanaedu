package com.pahanabilling.controller;

import com.pahanabilling.model.Bill;
import com.pahanabilling.service.BillingService;
import com.pahanabilling.service.impl.BillingServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/bills")
public class BillListController extends HttpServlet {
    private final BillingService billingService = new BillingServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Bill> bills = billingService.listAll();
        req.setAttribute("bills", bills);
        req.getRequestDispatcher("/bills.jsp").forward(req, resp);  // ✅

    }
}

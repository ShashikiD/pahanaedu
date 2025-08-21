package com.pahanabilling.controller;

import com.pahanabilling.model.Customer;
import com.pahanabilling.service.CustomerService;
import com.pahanabilling.service.impl.CustomerServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Optional;

@WebServlet("/customers/edit")
public class EditCustomerController extends HttpServlet {
    private final CustomerService customerService = new CustomerServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String accountNo = req.getParameter("accountNo");
        Optional<Customer> c = customerService.findByAccount(accountNo);
        if (c.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/customers?notfound=1");
            return;
        }
        req.setAttribute("customer", c.get());
        req.getRequestDispatcher("/editCustomer.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String accountNo = trim(req.getParameter("accountNo"));
        Optional<Customer> oc = customerService.findByAccount(accountNo);
        if (oc.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/customers?notfound=1");
            return;
        }

        Customer existing = oc.get();
        String name = trim(req.getParameter("name"));
        String address = trim(req.getParameter("address"));
        String phone = trim(req.getParameter("phone"));
        String unitsStr = trim(req.getParameter("units"));

        if (name != null && !name.isEmpty()) existing.setFullName(name);
        if (address != null && !address.isEmpty()) existing.setStreetAddress(address);
        if (phone != null && !phone.isEmpty()) existing.setPhoneNumber(phone);
        if (unitsStr != null && !unitsStr.isEmpty()) existing.setUnitsConsumed(Integer.parseInt(unitsStr));

        try {
            customerService.update(existing);
            resp.sendRedirect(req.getContextPath() + "/customers?updated=1");
        } catch (Exception ex) {
            req.setAttribute("customer", existing);
            req.setAttribute("error", ex.getMessage());
            req.getRequestDispatcher("/editCustomer.jsp").forward(req, resp);
        }
    }

    private String trim(String s) { return s == null ? null : s.trim(); }
}

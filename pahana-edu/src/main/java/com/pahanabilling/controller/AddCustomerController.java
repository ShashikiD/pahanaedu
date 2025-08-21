package com.pahanabilling.controller;

import com.pahanabilling.model.Customer;
import com.pahanabilling.service.CustomerService;
import com.pahanabilling.service.impl.CustomerServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/customers/add")
public class AddCustomerController extends HttpServlet {
    private final CustomerService customerService = new CustomerServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/addCustomer.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String accountNo = trim(req.getParameter("accountNo"));
        String name = trim(req.getParameter("name"));
        String address = trim(req.getParameter("address"));
        String phone = trim(req.getParameter("phone"));
        String unitsStr = trim(req.getParameter("units"));

        try {
            int units = unitsStr == null || unitsStr.isEmpty() ? 0 : Integer.parseInt(unitsStr);
            Customer c = new Customer.Builder()
                    .account(accountNo).name(name).address(address).phone(phone).units(units)
                    .build();

            customerService.create(c);
            resp.sendRedirect(req.getContextPath() + "/customers?created=1");
        } catch (Exception ex) {
            req.setAttribute("error", ex.getMessage());
            req.getRequestDispatcher("/addCustomer.jsp").forward(req, resp);
        }
    }

    private String trim(String s) { return s == null ? null : s.trim(); }
}

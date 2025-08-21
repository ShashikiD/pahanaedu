package com.pahanabilling.controller;

import com.pahanabilling.model.Customer;
import com.pahanabilling.service.CustomerService;
import com.pahanabilling.service.impl.CustomerServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/customers")
public class CustomerController extends HttpServlet {
    private final CustomerService customerService = new CustomerServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String q = req.getParameter("q");
        List<Customer> customers = customerService.listAll();
        req.setAttribute("customers", customers);
        req.getRequestDispatcher("/viewCustomers.jsp").forward(req, resp);


    }
}

package com.pahanabilling.controller;

import com.pahanabilling.service.CustomerService;
import com.pahanabilling.service.ItemService;
import com.pahanabilling.service.impl.CustomerServiceImpl;
import com.pahanabilling.service.impl.ItemServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "AdminDashboardController", urlPatterns = {"/admin"})
public class AdminDashboardController extends HttpServlet {
    private final CustomerService customerService = new CustomerServiceImpl();
    private final ItemService itemService = new ItemServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // If your services have count(), use them; else fall back to list size.
        int customerCount;
        int itemCount;
        try {
            customerCount = customerService.count();   // or: customerService.listAll().size()
        } catch (Throwable t) {
            customerCount = customerService.listAll().size();
        }
        try {
            itemCount = itemService.count();           // or: itemService.listAll().size()
        } catch (Throwable t) {
            itemCount = itemService.listAll().size();
        }

        req.setAttribute("customerCount", customerCount);
        req.setAttribute("itemCount", itemCount);

        req.getRequestDispatcher("/admin/dashboard.jsp").forward(req, resp);
    }
}

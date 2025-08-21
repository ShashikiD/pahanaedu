package com.pahanabilling.controller;

import com.pahanabilling.service.CustomerService;
import com.pahanabilling.service.impl.CustomerServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/customers/delete")
public class DeleteCustomerController extends HttpServlet {
    private final CustomerService customerService = new CustomerServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String accountNo = req.getParameter("accountNo");
        try {
            customerService.deleteByAccount(accountNo);
            resp.sendRedirect(req.getContextPath() + "/customers?deleted=1");
        } catch (Exception ex) {
            resp.sendRedirect(req.getContextPath() + "/customers?error=" + urlEncode(ex.getMessage()));
        }
    }

    private String urlEncode(String s) {
        try { return java.net.URLEncoder.encode(s, "UTF-8"); }
        catch (Exception e) { return "1"; }
    }
}

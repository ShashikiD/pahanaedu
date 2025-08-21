package com.pahanabilling.controller;

import com.pahanabilling.model.User;
import com.pahanabilling.service.UserService;
import com.pahanabilling.service.impl.UserServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/cashiers/add") // protected by AdminFilter urlPatterns={"/cashiers/*"}
public class AddCashierController extends HttpServlet {
    private final UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // If you have a separate page:
        req.getRequestDispatcher("/admin/addCashier.jsp").forward(req, resp);

        // If you show the form on the dashboard instead, use this line instead:
        // resp.sendRedirect(req.getContextPath() + "/admin");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        try {
            // Keep role consistent with the rest of the app
            User u = new User(username, password, "CASHIER");
            userService.create(u);

            // PRG: back to dashboard (or addCashier page) with a flag
            resp.sendRedirect(req.getContextPath() + "/admin?cashierAdded=1");
        } catch (Exception ex) {
            req.setAttribute("error", ex.getMessage());
            req.getRequestDispatcher("/admin/addCashier.jsp").forward(req, resp);
        }
    }
}

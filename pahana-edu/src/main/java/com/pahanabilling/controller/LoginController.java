package com.pahanabilling.controller;

import com.pahanabilling.model.User;
import com.pahanabilling.service.UserService;
import com.pahanabilling.service.impl.UserServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Optional;

@WebServlet("/login")
public class LoginController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession existing = req.getSession(false);
        if (existing != null && existing.getAttribute("user") != null) {
            resp.sendRedirect(req.getContextPath() + "/admin");
            return;
        }
        req.getRequestDispatcher("/login.jsp").forward(req, resp); // leading slash ✅
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String username = trim(req.getParameter("username"));
        String password = trim(req.getParameter("password"));

        // Basic input checks
        if (isBlank(username) || isBlank(password)) {
            req.setAttribute("error", "Username and password are required");
            req.setAttribute("username", username);
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }

        Optional<User> userOpt = userService.authenticate(username, password);
        if (userOpt.isPresent()) {
            // Session fixation protection: kill old, create new
            HttpSession old = req.getSession(false);
            if (old != null) old.invalidate();
            HttpSession session = req.getSession(true);
            User user = userOpt.get();
            session.setAttribute("user", user);
            session.setAttribute("role", user.getRole()); // convenience
            session.setMaxInactiveInterval(30 * 60); // 30 minutes

            // Optional: honor redirect saved by AuthFilter (only inside this app)
            String target = safeRedirect(req.getParameter("redirect"), req.getContextPath());
            resp.sendRedirect(target != null ? target : (req.getContextPath() + "/admin"));
        } else {
            req.setAttribute("error", "Invalid username or password");
            req.setAttribute("username", username);
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }

    private String trim(String s) { return s == null ? null : s.trim(); }
    private boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }

    // allow redirects only within the same context (prevents open redirects)
    private String safeRedirect(String redirect, String ctx) {
        if (redirect == null || redirect.isEmpty()) return null;
        // Must start with contextPath and a slash after it, e.g. /pahana-edu/...
        return redirect.startsWith(ctx + "/") ? redirect : null;
    }
}

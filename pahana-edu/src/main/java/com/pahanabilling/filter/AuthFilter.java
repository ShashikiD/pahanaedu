package com.pahanabilling.filter;

import com.pahanabilling.model.User;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import java.io.IOException;

@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest  req  = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        // Prevent cached back navigation after logout
        resp.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        resp.setHeader("Pragma", "no-cache");
        resp.setDateHeader("Expires", 0);

        String uri  = req.getRequestURI();
        String ctx  = req.getContextPath();
        String path = uri.substring(ctx.length());

        // Public endpoints / static resources — adjust if your paths differ
        boolean publicPath =
                path.equals("/login")
             || path.equals("/logout")
             || path.startsWith("/assets/")
             || path.startsWith("/css/")
             || path.startsWith("/js/")
             || path.startsWith("/images/")
             || path.startsWith("/WEB-INF/")      // never directly accessible, but be safe
             || path.endsWith(".css")
             || path.endsWith(".js")
             || path.endsWith(".png")
             || path.endsWith(".jpg")
             || path.endsWith(".jpeg")
             || path.endsWith(".ico");

        if (publicPath) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession(false);
        User user = (session == null) ? null : (User) session.getAttribute("user");

        if (user == null) {
            resp.sendRedirect(ctx + "/login");
            return;
        }

        chain.doFilter(request, response);
    }
}

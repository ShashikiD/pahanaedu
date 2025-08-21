package com.pahanabilling.filter;

import com.pahanabilling.model.User;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import java.io.IOException;

@WebFilter(urlPatterns = {"/cashiers/*"})
public class AdminFilter implements Filter {
  @Override
  public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
      throws IOException, ServletException {
    HttpServletRequest request = (HttpServletRequest) req;
    HttpServletResponse response = (HttpServletResponse) res;
    HttpSession session = request.getSession(false);
    User user = (session != null) ? (User) session.getAttribute("user") : null;

    boolean isAdmin = user != null && user.getRole() != null && user.getRole().equalsIgnoreCase("ADMIN");
    if (!isAdmin) {
      response.sendError(HttpServletResponse.SC_FORBIDDEN, "Admin access required");
      return;
    }
    chain.doFilter(req, res);
  }
}


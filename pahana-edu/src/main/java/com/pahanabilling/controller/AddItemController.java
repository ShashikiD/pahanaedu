package com.pahanabilling.controller;

import com.pahanabilling.model.Item;
import com.pahanabilling.service.ItemService;
import com.pahanabilling.service.impl.ItemServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet(name = "AddItemController", urlPatterns = {"/items/add"})
public class AddItemController extends HttpServlet {
    private final ItemService itemService = new ItemServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/addItem.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        BigDecimal price = new BigDecimal(req.getParameter("price"));
        int qty = Integer.parseInt(req.getParameter("quantity"));

        Item item = new Item();
        item.setLabel(name);
        item.setUnitPrice(price);
        item.setStockQty(qty);

        itemService.create(item);
        resp.sendRedirect(req.getContextPath() + "/items?created=1");
    }
}

package com.pahanabilling.controller;

import com.pahanabilling.model.Item;
import com.pahanabilling.service.ItemService;
import com.pahanabilling.service.impl.ItemServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Optional;

@WebServlet(name = "EditItemController", urlPatterns = {"/items/edit"})
public class EditItemController extends HttpServlet {
    private final ItemService itemService = new ItemServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id");
        if (idParam == null) {
            resp.sendRedirect(req.getContextPath() + "/items?badid=1");
            return;
        }
        int id = Integer.parseInt(idParam);
        Optional<Item> item = itemService.findById(id);
        if (item.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/items?notfound=1");
            return;
        }
        req.setAttribute("item", item.get());
        req.getRequestDispatcher("/editItem.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        BigDecimal price = new BigDecimal(req.getParameter("price"));
        int qty = Integer.parseInt(req.getParameter("quantity"));

        Item item = new Item();
        item.setId(id);
        item.setLabel(name);
        item.setUnitPrice(price);
        item.setStockQty(qty);

        itemService.update(item);
        resp.sendRedirect(req.getContextPath() + "/items?updated=1");
    }
}

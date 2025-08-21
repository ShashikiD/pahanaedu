package com.pahanabilling.controller;

import com.pahanabilling.model.Item;
import com.pahanabilling.service.ItemService;
import com.pahanabilling.service.impl.ItemServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ItemController", urlPatterns = {"/items"})
public class ItemController extends HttpServlet {
    private final ItemService itemService = new ItemServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String q = req.getParameter("q");
        List<Item> items = itemService.listAll();
        req.setAttribute("items", items);
        req.getRequestDispatcher("/items.jsp").forward(req, resp);

    }
}

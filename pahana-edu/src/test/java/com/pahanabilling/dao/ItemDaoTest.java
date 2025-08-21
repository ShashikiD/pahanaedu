package com.pahanabilling.dao;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.pahanabilling.dao.impl.ItemDaoImpl;
import com.pahanabilling.model.Item;

public class ItemDaoTest {

    private final ItemDao dao = new ItemDaoImpl();

    @Test
    @DisplayName("Item: create → findById → update → list/search → count → delete")
    void createFindUpdateListCountDelete() {
        Item i = new Item(0, "Book A", new BigDecimal("500.00"), 20);

        // create
        int id = dao.create(i);
        assertTrue(id > 0, "create should return generated id");

        // findById
        Item fetched = dao.findById(id).orElseThrow();
        assertEquals("Book A", fetched.getLabel());
        assertEquals(new BigDecimal("500.00"), fetched.getUnitPrice());
        assertEquals(20, fetched.getStockQty());

        // update
        fetched.setLabel("Book A (2nd Ed.)");
        fetched.setUnitPrice(new BigDecimal("550.00"));
        fetched.setStockQty(25);
        assertTrue(dao.update(fetched), "update should return true");

        Item after = dao.findById(id).orElseThrow();
        assertEquals("Book A (2nd Ed.)", after.getLabel());
        assertEquals(new BigDecimal("550.00"), after.getUnitPrice());
        assertEquals(25, after.getStockQty());

        // list & search
        List<Item> all = dao.listAll();
        assertTrue(all.stream().anyMatch(x -> x.getId() == id), "listAll should include our item");

        List<Item> search = dao.searchByName("book");
        assertTrue(search.stream().anyMatch(x -> x.getId() == id), "search should find our item");

        // count
        assertTrue(dao.count() >= 1, "count should be at least 1");

        // delete
        assertTrue(dao.delete(id), "delete should return true");
        assertTrue(dao.findById(id).isEmpty(), "item should be deleted");
    }
}

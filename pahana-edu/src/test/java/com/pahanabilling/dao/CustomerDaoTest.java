package com.pahanabilling.dao;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.pahanabilling.dao.impl.CustomerDaoImpl;
import com.pahanabilling.model.Customer;

public class CustomerDaoTest {

    private final CustomerDaoImpl dao = new CustomerDaoImpl();

    private static String acc() { return "C" + UUID.randomUUID().toString().substring(0, 8); }

    @Test
    @DisplayName("Customer: create → findByAccountNo → update → list/search → count → deleteByAccountNo")
    void createFindUpdateListCountDelete() {
        String accountNo = acc();
        Customer c = new Customer(0, accountNo, "Alice Perera", "Colombo 07", "0771234567", 42);

        // create
        int newId = dao.create(c);
        assertTrue(newId > 0, "create should return generated id");

        // findByAccountNo
        Customer found = dao.findByAccountNo(accountNo).orElseThrow();
        assertEquals("Alice Perera", found.getFullName());
        assertEquals("0771234567", found.getPhoneNumber());
        assertEquals(42, found.getUnitsConsumed());

        // update
        found.setFullName("Alice P.");
        found.setUnitsConsumed(50);
        assertTrue(dao.update(found), "update should return true");
        Customer after = dao.findByAccountNo(accountNo).orElseThrow();
        assertEquals("Alice P.", after.getFullName());
        assertEquals(50, after.getUnitsConsumed());

        // listAll + searchByName
        List<Customer> all = dao.listAll();
        assertTrue(all.stream().anyMatch(x -> accountNo.equals(x.getAccountNumber())), "listAll should include our customer");

        List<Customer> search = dao.searchByName("alice");
        assertTrue(search.stream().anyMatch(x -> accountNo.equals(x.getAccountNumber())), "search should find our customer");

        // count (>= 1)
        assertTrue(dao.count() >= 1, "count should be at least 1");

        // deleteByAccountNo
        assertTrue(dao.deleteByAccountNo(accountNo), "delete should return true");
        Optional<Customer> gone = dao.findByAccountNo(accountNo);
        assertTrue(gone.isEmpty(), "customer should be deleted");
    }
}

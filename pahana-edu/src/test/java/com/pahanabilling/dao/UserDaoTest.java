package com.pahanabilling.dao;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.pahanabilling.dao.impl.UserDaoImpl;
import com.pahanabilling.model.User;

public class UserDaoTest {

    private final UserDaoImpl dao = new UserDaoImpl();

    private static String uname() { return "u_" + UUID.randomUUID().toString().substring(0, 8); }

    @Test
    @DisplayName("User: create → findByUsername → login(findByCredentials)")
    void createAndFindAndLogin() {
        String username = uname();
        String password = "pw123"; // note: your DAO compares raw password per SQL
        User u = new User();
        u.setUsername(username);
        u.setPassword(password);
        u.setRole("cashier");

        // create
        dao.create(u);

        // findByUsername
        Optional<User> byName = dao.findByUsername(username);
        assertTrue(byName.isPresent());
        assertEquals("cashier", byName.get().getRole());

        // findByCredentials (login)
        Optional<User> login = dao.findByCredentials(username, password);
        assertTrue(login.isPresent(), "login should succeed with correct credentials");

        // negative login
        assertTrue(dao.findByCredentials(username, "wrong").isEmpty(), "login should fail with wrong password");
    }
}

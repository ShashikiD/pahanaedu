package com.pahanabilling.dao;

import com.pahanabilling.model.User;
import java.util.Optional;

public interface UserDao {
    Optional<User> findByCredentials(String username, String password);
    Optional<User> findByUsername(String username);
    void create(User user);
}

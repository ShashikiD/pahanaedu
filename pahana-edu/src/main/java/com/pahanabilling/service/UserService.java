package com.pahanabilling.service;

import com.pahanabilling.model.User;

import java.util.Optional;

public interface UserService {
    Optional<User> authenticate(String username, String password);
    void create(User user);
}

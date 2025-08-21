package com.pahanabilling.service.impl;

import com.pahanabilling.dao.UserDao;
import com.pahanabilling.dao.impl.UserDaoImpl;
import com.pahanabilling.model.User;
import com.pahanabilling.service.UserService;

import java.util.Optional;

public class UserServiceImpl implements UserService {

    private final UserDao userDao = new UserDaoImpl();

    @Override
    public Optional<User> authenticate(String username, String password) {
        if (username == null || password == null) return Optional.empty();
        return userDao.findByCredentials(username.trim(), password.trim());
    }

    @Override
    public void create(User user) {
        userDao.create(user);
    }
}

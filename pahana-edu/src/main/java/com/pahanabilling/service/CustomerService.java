package com.pahanabilling.service;

import com.pahanabilling.model.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerService {
    void create(Customer customer);
    Optional<Customer> findByAccount(String accountNo);
    void update(Customer customer);
    void deleteByAccount(String accountNo);
    List<Customer> listAll();
    List<Customer> searchByName(String query);
    int count();
}

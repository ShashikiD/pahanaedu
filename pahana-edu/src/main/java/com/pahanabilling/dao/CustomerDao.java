package com.pahanabilling.dao;

import com.pahanabilling.model.Customer;
import java.util.List;
import java.util.Optional;

public interface CustomerDao {
    int create(Customer c);
    Optional<Customer> findByAccountNo(String accountNo);
    boolean update(Customer c);
    boolean deleteByAccountNo(String accountNo);
    List<Customer> listAll();
    List<Customer> searchByName(String query);
    int count();
}

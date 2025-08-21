package com.pahanabilling.service.impl;

import com.pahanabilling.dao.CustomerDao;
import com.pahanabilling.dao.impl.CustomerDaoImpl;
import com.pahanabilling.model.Customer;
import com.pahanabilling.service.CustomerService;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

public class CustomerServiceImpl implements CustomerService {

    private final CustomerDao customerDao = new CustomerDaoImpl();

    @Override
    public void create(Customer c) {
        // DB: unique(account_no) enforced
        customerDao.create(c);
    }

    @Override
    public Optional<Customer> findByAccount(String accountNo) {
        return customerDao.findByAccountNo(accountNo);
    }

    @Override
    public void update(Customer c) {
        if (!customerDao.update(c)) {
            throw new NoSuchElementException("Customer not found: " + c.getAccountNumber());
        }
    }

    @Override
    public void deleteByAccount(String accountNo) {
        if (!customerDao.deleteByAccountNo(accountNo)) {
            throw new NoSuchElementException("Customer not found: " + accountNo);
        }
    }

    @Override
    public List<Customer> listAll() {
        return customerDao.listAll();
    }

    @Override
    public List<Customer> searchByName(String query) {
        return customerDao.searchByName(query);
    }

    @Override
    public int count() {
        return customerDao.count();
    }
}

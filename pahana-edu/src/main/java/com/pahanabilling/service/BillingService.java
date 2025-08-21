package com.pahanabilling.service;

import com.pahanabilling.model.Bill;
import com.pahanabilling.model.Customer;

import java.math.BigDecimal;
import java.util.List;

public interface BillingService {
    BigDecimal calculate(int units);
    String generateBillId(String accountNo);
    void saveBill(Bill bill);
    void exportBillText(Bill bill, Customer customer);
    List<Bill> listAll();
}

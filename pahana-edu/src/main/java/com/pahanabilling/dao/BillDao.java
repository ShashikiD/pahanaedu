package com.pahanabilling.dao;

import com.pahanabilling.model.Bill;
import java.util.List;

public interface BillDao {
    void save(Bill bill);
    List<Bill> listAll();
}

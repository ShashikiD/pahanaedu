package com.pahanabilling.dao;

import com.pahanabilling.model.Item;
import java.util.List;
import java.util.Optional;

public interface ItemDao {
    int create(Item i);
    boolean update(Item i);
    boolean delete(int id);
    Optional<Item> findById(int id);
    List<Item> listAll();
    List<Item> searchByName(String query);
    int count();
}

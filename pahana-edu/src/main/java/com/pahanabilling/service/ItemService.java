package com.pahanabilling.service;

import com.pahanabilling.model.Item;

import java.util.List;
import java.util.Optional;

public interface ItemService {
    void create(Item item);
    void update(Item item);
    void delete(int id);
    Optional<Item> findById(int id);
    List<Item> listAll();
    List<Item> searchByName(String query);
    int count();
}

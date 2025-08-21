package com.pahanabilling.service.impl;

import com.pahanabilling.dao.ItemDao;
import com.pahanabilling.dao.impl.ItemDaoImpl;
import com.pahanabilling.model.Item;
import com.pahanabilling.service.ItemService;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

public class ItemServiceImpl implements ItemService {

    private final ItemDao itemDao = new ItemDaoImpl();

    @Override
    public void create(Item item) {
        itemDao.create(item);
    }

    @Override
    public void update(Item item) {
        if (!itemDao.update(item)) {
            throw new NoSuchElementException("Item not found: id=" + item.getId());
        }
    }

    @Override
    public void delete(int id) {
        if (!itemDao.delete(id)) {
            throw new NoSuchElementException("Item not found: id=" + id);
        }
    }

    @Override
    public Optional<Item> findById(int id) {
        return itemDao.findById(id);
    }

    @Override
    public List<Item> listAll() {
        return itemDao.listAll();
    }

    @Override
    public List<Item> searchByName(String query) {
        return itemDao.searchByName(query);
    }

    @Override
    public int count() {
        return itemDao.count();
    }
}

package com.pahanabilling.dao.impl;

import com.pahanabilling.dao.DBConnection;
import com.pahanabilling.dao.DaoException;
import com.pahanabilling.dao.ItemDao;
import com.pahanabilling.model.Item;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ItemDaoImpl implements ItemDao {

    @Override
    public int create(Item i) {
        String sql = "INSERT INTO items(label, unit_price, stock_qty) VALUES (?,?,?)";
        try (Connection con = DBConnection.get();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, i.getLabel());
            ps.setBigDecimal(2, i.getUnitPrice());
            ps.setInt(3, i.getStockQty());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) { if (rs.next()) return rs.getInt(1); }
            return 0;
        } catch (SQLException e) {
            throw new DaoException("Create item failed", e);
        }
    }

    @Override
    public boolean update(Item i) {
        String sql = "UPDATE items SET label=?, unit_price=?, stock_qty=? WHERE id=?";
        try (Connection con = DBConnection.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, i.getLabel());
            ps.setBigDecimal(2, i.getUnitPrice());
            ps.setInt(3, i.getStockQty());
            ps.setInt(4, i.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DaoException("Update item failed", e);
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM items WHERE id=?";
        try (Connection con = DBConnection.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DaoException("Delete item failed", e);
        }
    }

    @Override
    public Optional<Item> findById(int id) {
        String sql = "SELECT id, label, unit_price, stock_qty FROM items WHERE id=?";
        try (Connection con = DBConnection.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(map(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DaoException("Find item failed", e);
        }
    }

    @Override
    public List<Item> listAll() {
        String sql = "SELECT id, label, unit_price, stock_qty FROM items ORDER BY id DESC";
        List<Item> out = new ArrayList<>();
        try (Connection con = DBConnection.get();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) out.add(map(rs));
            return out;
        } catch (SQLException e) {
            throw new DaoException("List items failed", e);
        }
    }

    @Override
    public List<Item> searchByName(String query) {
        String sql = "SELECT id, label, unit_price, stock_qty FROM items WHERE LOWER(label) LIKE ? ORDER BY label";
        List<Item> out = new ArrayList<>();
        try (Connection con = DBConnection.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + (query == null ? "" : query.toLowerCase()) + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(map(rs));
                return out;
            }
        } catch (SQLException e) {
            throw new DaoException("Search items failed", e);
        }
    }

    @Override
    public int count() {
        String sql = "SELECT COUNT(*) FROM items";
        try (Connection con = DBConnection.get();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next(); return rs.getInt(1);
        } catch (SQLException e) {
            throw new DaoException("Count items failed", e);
        }
    }

    private Item map(ResultSet rs) throws SQLException {
        return new Item(
            rs.getInt("id"),
            rs.getString("label"),
            rs.getBigDecimal("unit_price"),
            rs.getInt("stock_qty")
        );
    }
}

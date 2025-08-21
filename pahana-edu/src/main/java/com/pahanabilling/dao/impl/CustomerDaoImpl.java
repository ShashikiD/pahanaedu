package com.pahanabilling.dao.impl;

import com.pahanabilling.dao.CustomerDao;
import com.pahanabilling.dao.DBConnection;
import com.pahanabilling.dao.DaoException;
import com.pahanabilling.model.Customer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CustomerDaoImpl implements CustomerDao {

    @Override
    public int create(Customer c) {
        String sql = "INSERT INTO customers(account_no, full_name, address, phone, units) VALUES (?,?,?,?,?)";
        try (Connection con = DBConnection.get();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getAccountNumber());
            ps.setString(2, c.getFullName());
            ps.setString(3, c.getStreetAddress());
            ps.setString(4, c.getPhoneNumber());
            ps.setInt(5, c.getUnitsConsumed());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
            return 0;
        } catch (SQLException e) {
            throw new DaoException("Create customer failed", e);
        }
    }

    @Override
    public Optional<Customer> findByAccountNo(String accountNo) {
        String sql = "SELECT id, account_no, full_name, address, phone, units FROM customers WHERE account_no=?";
        try (Connection con = DBConnection.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, accountNo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(map(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new DaoException("Find customer failed", e);
        }
    }

    @Override
    public boolean update(Customer c) {
        String sql = "UPDATE customers SET full_name=?, address=?, phone=?, units=? WHERE id=?";
        try (Connection con = DBConnection.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getFullName());
            ps.setString(2, c.getStreetAddress());
            ps.setString(3, c.getPhoneNumber());
            ps.setInt(4, c.getUnitsConsumed());
            ps.setInt(5, c.getCustomerId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DaoException("Update customer failed", e);
        }
    }

    @Override
    public boolean deleteByAccountNo(String accountNo) {
        String sql = "DELETE FROM customers WHERE account_no=?";
        try (Connection con = DBConnection.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, accountNo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DaoException("Delete customer failed", e);
        }
    }

    @Override
    public List<Customer> listAll() {
        String sql = "SELECT id, account_no, full_name, address, phone, units FROM customers ORDER BY id DESC";
        List<Customer> out = new ArrayList<>();
        try (Connection con = DBConnection.get();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) out.add(map(rs));
            return out;
        } catch (SQLException e) {
            throw new DaoException("List customers failed", e);
        }
    }

    @Override
    public List<Customer> searchByName(String query) {
        String sql = "SELECT id, account_no, full_name, address, phone, units FROM customers WHERE LOWER(full_name) LIKE ? ORDER BY full_name";
        List<Customer> out = new ArrayList<>();
        try (Connection con = DBConnection.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + (query == null ? "" : query.toLowerCase()) + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(map(rs));
                return out;
            }
        } catch (SQLException e) {
            throw new DaoException("Search customers failed", e);
        }
    }

    @Override
    public int count() {
        String sql = "SELECT COUNT(*) FROM customers";
        try (Connection con = DBConnection.get();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next(); return rs.getInt(1);
        } catch (SQLException e) {
            throw new DaoException("Count customers failed", e);
        }
    }

    private Customer map(ResultSet rs) throws SQLException {
        return new Customer(
            rs.getInt("id"),
            rs.getString("account_no"),
            rs.getString("full_name"),
            rs.getString("address"),
            rs.getString("phone"),
            rs.getInt("units")
        );
    }
}

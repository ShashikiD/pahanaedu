package com.pahanabilling.dao.impl;

import com.pahanabilling.dao.BillDao;
import com.pahanabilling.dao.DBConnection;
import com.pahanabilling.dao.DaoException;
import com.pahanabilling.model.Bill;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BillDaoImpl implements BillDao {

    @Override
    public void save(Bill bill) {
        String sql = "INSERT INTO bills(bill_id, account_no, units, total, created_at) VALUES (?,?,?,?,?)";
        try (Connection con = DBConnection.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, bill.getBillId());
            ps.setString(2, bill.getCustomerAccountNo());
            ps.setInt(3, bill.getUnits());
            ps.setBigDecimal(4, bill.getTotalAmount());
            ps.setTimestamp(5, Timestamp.valueOf(bill.getCreatedAt()));
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException("Save bill failed", e);
        }
    }

    @Override
    public List<Bill> listAll() {
        String sql = "SELECT bill_id, account_no, units, total, created_at FROM bills ORDER BY created_at DESC";
        List<Bill> out = new ArrayList<>();
        try (Connection con = DBConnection.get();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) out.add(map(rs));
            return out;
        } catch (SQLException e) {
            throw new DaoException("List bills failed", e);
        }
    }

    private Bill map(ResultSet rs) throws SQLException {
        return new Bill(
            rs.getString("bill_id"),
            rs.getString("account_no"),
            rs.getInt("units"),
            rs.getBigDecimal("total"),
            rs.getTimestamp("created_at").toLocalDateTime()
        );
    }
}

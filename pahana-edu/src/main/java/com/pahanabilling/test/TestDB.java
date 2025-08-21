package com.pahanabilling.test;

import java.sql.Connection;
import java.sql.DatabaseMetaData;

import com.pahanabilling.dao.DBConnection;

public class TestDB {
    public static void main(String[] args) {
        try (Connection con = DBConnection.get()) {
            DatabaseMetaData md = con.getMetaData();
            System.out.println("Connected!");
            System.out.println("DB: " + md.getDatabaseProductName() + " " + md.getDatabaseProductVersion());
            System.out.println("Driver: " + md.getDriverName() + " " + md.getDriverVersion());
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("DB connection failed: " + e.getMessage());
            System.exit(1);
        }
    }
}

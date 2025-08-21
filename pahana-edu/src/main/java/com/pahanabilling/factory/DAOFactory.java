package com.pahanabilling.factory;

import com.pahanabilling.dao.BillDao;
import com.pahanabilling.dao.CustomerDao;
import com.pahanabilling.dao.ItemDao;
import com.pahanabilling.dao.UserDao;
import com.pahanabilling.dao.impl.BillDaoImpl;
import com.pahanabilling.dao.impl.CustomerDaoImpl;
import com.pahanabilling.dao.impl.ItemDaoImpl;
import com.pahanabilling.dao.impl.UserDaoImpl;

/**
 * Simple factory to centralize DAO creation.
 * You can later change it to provide file-based DAOs or mock DAOs for testing.
 */
public class DAOFactory {

    private DAOFactory() {
        // private constructor to prevent instantiation
    }

    public static CustomerDao getCustomerDAO() {
        return new CustomerDaoImpl();
    }

    public static ItemDao getItemDAO() {
        return new ItemDaoImpl();
    }

    public static UserDao getUserDAO() {
        return new UserDaoImpl();
    }
    public static BillDao getBillDAO() {
        return new BillDaoImpl();
    }

}

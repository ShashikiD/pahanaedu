package com.pahanabilling.model;

import java.util.Objects;

public class Customer {
    private int customerId;
    private String accountNumber;  
    private String fullName;       
    private String streetAddress;   
    private String phoneNumber;     
    private int unitsConsumed;      

    public Customer() {}

    public Customer(int customerId, String accountNumber, String fullName,
                    String streetAddress, String phoneNumber, int unitsConsumed) {
        this.customerId = customerId;
        setAccountNumber(accountNumber);
        setFullName(fullName);
        setStreetAddress(streetAddress);
        setPhoneNumber(phoneNumber);
        setUnitsConsumed(unitsConsumed);
    }

    // --- Builder (optional) ---
    public static class Builder {
        private int customerId;
        private String accountNumber;
        private String fullName;
        private String streetAddress;
        private String phoneNumber;
        private int unitsConsumed;

        public Builder id(int id) { this.customerId = id; return this; }
        public Builder account(String acc) { this.accountNumber = acc; return this; }
        public Builder name(String name) { this.fullName = name; return this; }
        public Builder address(String addr) { this.streetAddress = addr; return this; }
        public Builder phone(String phone) { this.phoneNumber = phone; return this; }
        public Builder units(int units) { this.unitsConsumed = units; return this; }
        public Customer build() {
            return new Customer(customerId, accountNumber, fullName, streetAddress, phoneNumber, unitsConsumed);
        }
    }

    // --- Getters/Setters ---
    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber == null ? null : accountNumber.trim();
    }

    
    public String getAccountNo() { return getAccountNumber(); }
    public void setAccountNo(String accountNo) { setAccountNumber(accountNo); }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) {
        this.fullName = fullName == null ? null : fullName.trim();
    }

  
    public String getName() { return getFullName(); }
    public void setName(String name) { setFullName(name); }

    public String getStreetAddress() { return streetAddress; }
    public void setStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress == null ? null : streetAddress.trim();
    }

   
    public String getAddress() { return getStreetAddress(); }
    public void setAddress(String address) { setStreetAddress(address); }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber == null ? null : phoneNumber.trim();
    }

  
    public String getPhone() { return getPhoneNumber(); }
    public void setPhone(String phone) { setPhoneNumber(phone); }

    public int getUnitsConsumed() { return unitsConsumed; }
    public void setUnitsConsumed(int unitsConsumed) {
        if (unitsConsumed < 0) throw new IllegalArgumentException("Units cannot be negative");
        this.unitsConsumed = unitsConsumed;
    }

   
    public int getUnits() { return getUnitsConsumed(); }
    public void setUnits(int units) { setUnitsConsumed(units); }

    // --- Object overrides ---
    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer)) return false;
        Customer that = (Customer) o;
        return customerId == that.customerId &&
               Objects.equals(accountNumber, that.accountNumber);
    }
    @Override public int hashCode() {
        return Objects.hash(customerId, accountNumber);
    }
    @Override public String toString() {
        return "Customer{id=" + customerId +
               ", account='" + accountNumber + '\'' +
               ", name='" + fullName + '\'' +
               ", units=" + unitsConsumed + '}';
    }
}

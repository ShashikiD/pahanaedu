package com.pahanabilling.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;


public class Bill {
    private String billId;               
    private String customerAccountNo;
    private int units;
    private BigDecimal totalAmount;
    private LocalDateTime createdAt;

    public Bill() {}

    public Bill(String billId, String customerAccountNo, int units, BigDecimal totalAmount, LocalDateTime createdAt) {
        setBillId(billId);
        setCustomerAccountNo(customerAccountNo);
        setUnits(units);
        setTotalAmount(totalAmount);
        setCreatedAt(createdAt);
    }

    // --- Builder (optional) ---
    public static class Builder {
        private String billId;
        private String customerAccountNo;
        private int units;
        private BigDecimal totalAmount = BigDecimal.ZERO;
        private LocalDateTime createdAt = LocalDateTime.now();

        public Builder id(String id) { this.billId = id; return this; }
        public Builder account(String acc) { this.customerAccountNo = acc; return this; }
        public Builder units(int units) { this.units = units; return this; }
        public Builder total(BigDecimal total) { this.totalAmount = total; return this; }
        public Builder at(LocalDateTime ts) { this.createdAt = ts; return this; }
        public Bill build() { return new Bill(billId, customerAccountNo, units, totalAmount, createdAt); }
    }

    // --- Getters/Setters ---
    public String getBillId() { return billId; }
    public void setBillId(String billId) { this.billId = billId == null ? null : billId.trim(); }

    public String getCustomerAccountNo() { return customerAccountNo; }
    public void setCustomerAccountNo(String customerAccountNo) {
        this.customerAccountNo = customerAccountNo == null ? null : customerAccountNo.trim();
    }

    public int getUnits() { return units; }
    public void setUnits(int units) {
        if (units < 0) throw new IllegalArgumentException("Units cannot be negative");
        this.units = units;
    }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) {
        if (totalAmount == null) totalAmount = BigDecimal.ZERO;
        if (totalAmount.signum() < 0) throw new IllegalArgumentException("Total cannot be negative");
        this.totalAmount = totalAmount;
    }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt == null ? LocalDateTime.now() : createdAt;
    }

    // --- Object overrides ---
    @Override public String toString() {
        return "Bill{id='" + billId + "', acc='" + customerAccountNo + "', units=" + units +
               ", total=" + totalAmount + ", at=" + createdAt + "}";
    }
    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Bill)) return false;
        Bill bill = (Bill) o;
        return Objects.equals(billId, bill.billId);
    }
    @Override public int hashCode() { return Objects.hash(billId); }
}

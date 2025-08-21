package com.pahanabilling.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Inventory item (slight changes: BigDecimal for money, renamed internals).
 */
public class Item {
    private int id;
    private String label;             
    private BigDecimal unitPrice;     
    private int stockQty;             

    public Item() {}

    public Item(int id, String label, BigDecimal unitPrice, int stockQty) {
        this.id = id;
        setLabel(label);
        setUnitPrice(unitPrice);
        setStockQty(stockQty);
    }

    // --- Getters/Setters ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getLabel() { return label; }
    public void setLabel(String label) {
        this.label = label == null ? null : label.trim();
    }

    // Compatibility with previous getName/setName
    public String getName() { return getLabel(); }
    public void setName(String name) { setLabel(name); }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) {
        if (unitPrice == null) unitPrice = BigDecimal.ZERO;
        if (unitPrice.signum() < 0) throw new IllegalArgumentException("Price cannot be negative");
        this.unitPrice = unitPrice;
    }

    // Compatibility with previous double price
    public double getPrice() { return unitPrice.doubleValue(); }
    public void setPrice(double price) { setUnitPrice(BigDecimal.valueOf(price)); }

    public int getStockQty() { return stockQty; }
    public void setStockQty(int stockQty) {
        if (stockQty < 0) throw new IllegalArgumentException("Quantity cannot be negative");
        this.stockQty = stockQty;
    }

    // Compatibility with previous quantity
    public int getQuantity() { return getStockQty(); }
    public void setQuantity(int quantity) { setStockQty(quantity); }

    // --- Object overrides ---
    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Item)) return false;
        Item item = (Item) o;
        return id == item.id;
    }
    @Override public int hashCode() { return Objects.hash(id); }
    @Override public String toString() {
        return "Item{id=" + id + ", label='" + label + "', price=" + unitPrice + ", qty=" + stockQty + "}";
    }
}

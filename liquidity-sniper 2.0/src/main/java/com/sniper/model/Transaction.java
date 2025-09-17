package com.sniper.model;

import java.math.BigDecimal;
import java.math.BigInteger;


public class Transaction {
    private String hash;
    private String tokenPair;  // e.g., "ETH/USDC"
    private BigDecimal amount; // Transaction size
    private BigDecimal price;  // Price per token (calculated)
    private BigInteger gasPrice;

    // Constructor
    public Transaction(String hash, String tokenPair, BigDecimal amount, BigDecimal price) {
        this.hash = hash;
        this.tokenPair = tokenPair;
        this.amount = amount;
        this.price = price;
    }

    // Price Setter (with validation)
    public void setPrice(BigDecimal price) {
        if (price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.price = price;
    }

    // Getters
    public BigDecimal getPrice() {
        return this.price;
    }

    // Example calculation method
    public BigDecimal calculateUsdValue() {
        return amount.multiply(price);
    }

    // Other getters/setters...
}

package com.bank.model;

import java.math.BigDecimal;

public class Transaction {
    private Long id;
    private BigDecimal amount;
    private TransactionType type;
    private String description;

    //Parameterized Constructor
    public Transaction(Long id, BigDecimal amount, TransactionType type, String description) {
        this.id = id;
        this.amount = amount;
        this.type = type;
        this.description = description;
    }
    //Getters


    public Long getId() {
        return id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public TransactionType getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", amount=" + amount +
                ", type='" + type + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}

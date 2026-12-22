package com.lawsongl.lawsongl_app.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction{
    private Long id;
    private String accountNumber;
    private BigDecimal amount;
    private String description;
    private LocalDateTime createdAt;

    public Transaction() {
    }

    public Transaction(Long id, String accountNumber,
                       BigDecimal amount, String description) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.description = description;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
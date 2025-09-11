package com.nagesh.bank.app.RealTimeBankProject.entity;

import jakarta.persistence.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "accounts", indexes = {@Index(columnList = "accountNumber", unique = true)})
@EntityListeners(AuditingEntityListener.class)
public class Account {
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 32)
    private String accountNumber;

    @Column(nullable = false)
    private Long customerId;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal balance;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Version
    private Long version;

    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    public enum Status {ACTIVE, FROZEN, CLOSED}

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public OffsetDateTime getCreatedAt() {

        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {

        this.createdAt = createdAt;
    }

    public OffsetDateTime getUpdatedAt() {

        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {

        this.updatedAt = updatedAt;
    }

    @PrePersist
//@PrePersist is a shortcut to run some code automatically before inserting a new record into the database.
    public void prePersist() {
        if (balance == null) balance = BigDecimal.ZERO;
        if (status == null) status = Status.ACTIVE;
        createdAt = OffsetDateTime.now();
        updatedAt = createdAt;
    }

    @PreUpdate//runs before UPDATE (every modification).
    public void preUpdate() {

        updatedAt = OffsetDateTime.now();
    }
}

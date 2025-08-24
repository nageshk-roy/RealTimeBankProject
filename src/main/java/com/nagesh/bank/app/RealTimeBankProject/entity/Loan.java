package com.nagesh.bank.app.RealTimeBankProject.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity @Table(name = "loans")
public class Loan {
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public BigDecimal getPrincipal() {
        return principal;
    }

    public void setPrincipal(BigDecimal principal) {
        this.principal = principal;
    }

    public BigDecimal getEmi() {
        return emi;
    }

    public void setEmi(BigDecimal emi) {
        this.emi = emi;
    }

    public Integer getTenureMonths() {
        return tenureMonths;
    }

    public void setTenureMonths(Integer tenureMonths) {
        this.tenureMonths = tenureMonths;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getDisbursedAt() {
        return disbursedAt;
    }

    public void setDisbursedAt(LocalDate disbursedAt) {
        this.disbursedAt = disbursedAt;
    }

    private Long customerId;
    private BigDecimal principal;
    private BigDecimal emi;
    private Integer tenureMonths;
    private String status; // APPLIED, APPROVED, DISBURSED, CLOSED
    private LocalDate disbursedAt;
}

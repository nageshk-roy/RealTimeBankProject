package com.nagesh.bank.app.RealTimeBankProject.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class TransferRequest {
    @NotBlank
    private String fromAccount;
    @NotBlank
    private String toAccount;

     @NotBlank
     public String getFromAccount() {
        return fromAccount;
    }

    public void setFromAccount(@NotBlank String fromAccount) {
        this.fromAccount = fromAccount;
    }

    public @NotBlank String getToAccount() {
        return toAccount;
    }

    public void setToAccount(@NotBlank String toAccount) {
        this.toAccount = toAccount;
    }

    public @NotNull @Positive BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(@NotNull @Positive BigDecimal amount) {
        this.amount = amount;
    }

    public @NotBlank String getCurrency() {
        return currency;
    }

    public void setCurrency(@NotBlank String currency) {
        this.currency = currency;
    }

    @NotNull
    @Positive
    private BigDecimal amount;
    @NotBlank
    private String currency;
}

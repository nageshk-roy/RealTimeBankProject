package com.nagesh.bank.app.RealTimeBankProject.dto;

import jakarta.validation.constraints.*;

public class CreateAccountRequest {
    @NotNull private Long customerId;

    public @NotBlank String getCurrency() {
        return currency;
    }

    public void setCurrency(@NotBlank String currency) {
        this.currency = currency;
    }

    public @NotNull Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(@NotNull Long customerId) {
        this.customerId = customerId;
    }

    @NotBlank private String currency; // e.g., INR
}

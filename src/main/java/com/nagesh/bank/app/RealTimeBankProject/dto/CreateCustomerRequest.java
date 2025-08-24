package com.nagesh.bank.app.RealTimeBankProject.dto;

import jakarta.validation.constraints.*;

public class CreateCustomerRequest {
    @NotBlank private String name;

    public @NotBlank String getName() {
        return name;
    }

    public void setName(@NotBlank String name) {
        this.name = name;
    }

    public @Email @NotBlank String getEmail() {
        return email;
    }

    public void setEmail(@Email @NotBlank String email) {
        this.email = email;
    }

    public @NotBlank String getPassword() {
        return password;
    }

    public void setPassword(@NotBlank String password) {
        this.password = password;
    }

    @Email @NotBlank private String email;
    @NotBlank private String password;
}
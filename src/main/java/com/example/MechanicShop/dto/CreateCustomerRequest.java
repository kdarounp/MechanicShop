package com.example.MechanicShop.dto;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.*;



public record CreateCustomerRequest(
        @NotBlank String fullName,
        @NotBlank String phone,
        @Email @Nullable String email
) {}

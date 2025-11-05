package com.example.MechanicShop.dto;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.*;

public record CreateVehicleRequest(
        @NotNull Long customerId,
        @NotBlank String make,
        @NotBlank String model,
        @Nullable Integer modelYear,
        @Nullable String plate,
        @Nullable String vin,
        @Nullable Integer mileage,
        @Nullable String notes
) {
}

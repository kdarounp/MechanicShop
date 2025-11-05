package com.example.MechanicShop.dto;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.*;

import java.time.Instant;
import java.util.List;

public record CreateAppointmentRequest(
        @NotNull Long customerId,
        @NotNull Long vehicleId,
        @NotNull Instant start,
        @NotEmpty List<Long> serviceItemIds,
        @Nullable String notes
) {}

package com.example.MechanicShop.dto;

import java.time.Instant;

public record AppointmentResponse(
        Long id,
        Long customerId,
        Long vehicleId,
        Instant start,
        Instant end,
        String status
) {
}

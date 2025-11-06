package com.example.MechanicShop.controller;

import com.example.MechanicShop.domain.Appointment;
import com.example.MechanicShop.dto.AppointmentResponse;
import com.example.MechanicShop.dto.CreateAppointmentRequest;
import com.example.MechanicShop.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/appointments")
public class AppointmentController {
    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<AppointmentResponse> create(@RequestBody @Valid CreateAppointmentRequest req){
        Appointment a = bookingService.book(req.customerId(),
                req.vehicleId(),
                req.start(),
                req.serviceItemIds(),
                req.notes());

        return ResponseEntity.ok(new AppointmentResponse(
                a.getId(),
                a.getCustomer().getId(),
                a.getVehicle().getId(),
                a.getStart(),
                a.getEnd(),
                a.getStatus().name()
        )); //TODO: use a mapper
    }
}

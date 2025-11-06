package com.example.MechanicShop.controller;

import com.example.MechanicShop.domain.Customer;
import com.example.MechanicShop.domain.Vehicle;
import com.example.MechanicShop.dto.CreateVehicleRequest;
import com.example.MechanicShop.repo.CustomerRepository;
import com.example.MechanicShop.repo.VehicleRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class VehicleController {
    private final VehicleRepository vehicleRepo;
    private final CustomerRepository customerRepo;

    @PostMapping("/customers/{customerId}/vehicles")
    public ResponseEntity<Vehicle> add(@PathVariable Long customerId, @RequestBody @Valid CreateVehicleRequest req){
        Customer c = customerRepo.findById(customerId).orElseThrow();
        Vehicle v = Vehicle.builder()
                .customer(c)
                .make(req.make())
                .model(req.model())
                .modelYear(req.modelYear())
                .plate(req.plate())
                .vin(req.vin())
                .mileage(req.mileage())
                .notes(req.notes())
                .build();

        //var vehicle = vehicleRepo.save(v);
        //return ResponseEntity.ok(vehicle);

        return ResponseEntity.ok(vehicleRepo.save(v));
    }

    @GetMapping("/customers/{customerId}/vehicles")
    public List<Vehicle> list(@PathVariable Long customerId){
        return vehicleRepo.findByCustomerId(customerId);
    }


}

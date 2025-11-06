package com.example.MechanicShop.controller;

import com.example.MechanicShop.domain.Customer;
import com.example.MechanicShop.dto.CreateCustomerRequest;
import com.example.MechanicShop.repo.CustomerRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerRepository repo;

    @PostMapping
    public ResponseEntity<Customer> create(@RequestBody @Valid CreateCustomerRequest req){
        Customer c = Customer.builder()
                .fullName(req.fullName())
                .phone(req.phone())
                .email(req.email())
                .build();
        return ResponseEntity.ok(repo.save(c));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> get(@PathVariable Long id){
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }
}

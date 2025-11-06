package com.example.MechanicShop.controller;


import com.example.MechanicShop.domain.ServiceItem;
import com.example.MechanicShop.repo.ServiceItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/services")
public class ServiceCatalogController {
    private final ServiceItemRepository repo;

    @GetMapping
    public List<ServiceItem> listActive() {
        return repo.findByIsActiveTrue();
    }
}


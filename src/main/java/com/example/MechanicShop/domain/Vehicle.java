package com.example.MechanicShop.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vehicles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicle {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false, fetch = FetchType.LAZY)
    @JoinColumn(name="customer_id")
    private Customer customer;

    @Column(nullable=false, length=60)
    private String make;

    @Column(nullable=false, length=60)
    private String model;

    @Column(name="model_year")
    private Integer modelYear;

    @Column(length=20)
    private String plate;

    @Column(length=32)
    private String vin;

    private Integer mileage;

    @Column(columnDefinition = "text")
    private String notes;

}

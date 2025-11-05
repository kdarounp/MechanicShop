package com.example.MechanicShop.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "service_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(name = "default_duration_min", nullable=false )
    private Integer defaultDurationMin;

    @Column(nullable = false)
    private boolean isActive;

}

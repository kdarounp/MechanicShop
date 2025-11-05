package com.example.MechanicShop.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "appointments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false, fetch=FetchType.LAZY)
    @JoinColumn(name="customer_id")
    private Customer customer;

    @ManyToOne(optional=false, fetch=FetchType.LAZY)
    @JoinColumn(name="vehicle_id")
    private Vehicle vehicle;

    @Column(name="start_time", nullable=false)
    private Instant start;

    @Column(name="end_time", nullable=false)
    private Instant end;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=20)
    private AppointmentStatus status;

    @Version
    private Long version;

    @Column(columnDefinition = "text")
    private String notes;
}

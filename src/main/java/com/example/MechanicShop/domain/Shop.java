package com.example.MechanicShop.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "shop")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Shop {
    @Id
    private Long id; //fixed 1 for MVP

    @Column(nullable = false, length = 120)
    private String name;
}

package com.example.MechanicShop.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;

@Entity
@Table(name = "shop_hours", uniqueConstraints = @UniqueConstraint(name = "uq_shop_day", columnNames = {"shop_id", "day_of_week"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShopHours {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "shop_id")
    private Shop shop;

    @Column(name="day_of_week", nullable=false)
    private Integer dayOfWeek; // 1=Mon … 7=Sun

    @Column(name="open_time", nullable=false)
    private LocalTime openTime;

    @Column(name="close_time", nullable=false)
    private LocalTime closeTime;
}

package com.example.MechanicShop.repo;

import com.example.MechanicShop.domain.ShopHours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShopHoursRepository extends JpaRepository<ShopHours, Long> {
    public List<ShopHours> findByShopIdOrderByDayOfWeekAsc(Long shopId);
}

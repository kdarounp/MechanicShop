package com.example.MechanicShop.repo;

import com.example.MechanicShop.domain.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    @Query("""
           SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE false END
           FROM Appointment a
           WHERE a.start < :end AND a.end > :start
           """)
    boolean existsOverlap(Instant start, Instant end);

}

package com.example.MechanicShop.service;

import com.example.MechanicShop.domain.*;
import com.example.MechanicShop.repo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.*;
import java.util.*;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class BookingService {
    private final CustomerRepository customerRepo;
    private final VehicleRepository vehicleRepo;
    private final ServiceItemRepository serviceRepo;
    private final ShopHoursRepository hoursRepo;
    private final AppointmentRepository apptRepo;

    // fixed context
    private static final ZoneId SHOP_TZ = ZoneId.of("America/Toronto");
    private static final Long SHOP_ID = 1L;

    @Transactional
    public Appointment book(Long customerId, Long vehicleId, Instant startUtc,
                            List<Long> serviceItemIds, String notes){
        //load customer
        Customer customer = customerRepo.findById(customerId)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));

        //load the vehicle
        Vehicle vehicle = vehicleRepo.findById(vehicleId)
                .orElseThrow(() -> new IllegalArgumentException("Vehicle not found"));

        //load requested services & Verifies every ID actually resolved; otherwise, aborts.
        List<ServiceItem> services = serviceRepo.findAllById(serviceItemIds);
        if(services.size() != serviceItemIds.size()) throw new IllegalArgumentException("One or more services not found");

        //compute total duration
        int totalMin = services.stream()
                .mapToInt(ServiceItem::getDefaultDurationMin)
                .sum();

        // Convert start time from UTC to shop local time; compute end time
        ZonedDateTime startZ = startUtc.atZone(ZoneOffset.UTC).withZoneSameInstant(SHOP_TZ);
        ZonedDateTime endZ   = startZ.plusMinutes(totalMin);
        Instant endUtc = endZ.withZoneSameInstant(ZoneOffset.UTC).toInstant();

        //Build a map of shop hours by day of week
        Map<Integer, LocalTime[]> byDOW = hoursRepo.findByShopIdOrderByDayOfWeekAsc(SHOP_ID)
                .stream()
                .collect(Collectors.toMap(
                        ShopHours::getDayOfWeek,
                        h -> new LocalTime[]{h.getOpenTime(), h.getCloseTime()}
                ));

        //Check the appointment fits within shop hours
        if (!TimeUtils.withinHours(startZ.toLocalDate(), startZ, endZ, byDOW)) {
            throw new IllegalArgumentException("Appointment outside shop hours");
        }

        //Check for overlaps with existing appointments
        if (apptRepo.existsOverlap(startUtc, endUtc)) {
            throw new IllegalStateException("Time slot not available");
        }

        //Create the Appointment entity
        Appointment appt = Appointment.builder()
                .customer(customer)
                .vehicle(vehicle)
                .start(startUtc)
                .end(endUtc)
                .status(AppointmentStatus.CONFIRMED)
                .notes(notes)
                .build();

        return apptRepo.save(appt);

    }



}

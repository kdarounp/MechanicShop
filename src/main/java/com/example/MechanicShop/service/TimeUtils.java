package com.example.MechanicShop.service;

import java.time.*;
import java.util.*;

public final class TimeUtils {
    private TimeUtils(){};

    // Returns true if the [start,end) interval lies fully within shop hours for that date
    public static boolean withinHours(LocalDate date, ZonedDateTime startZ, ZonedDateTime endZ,
                                      Map<Integer, LocalTime[]> hoursByDOW){

        // Compute the day-of-week from the start time
        int dow = startZ.getDayOfWeek().getValue();

        //look up opening hours for dow
        LocalTime[] range = hoursByDOW.get(dow);

        // Build the opening and closing instants as LocalDateTime by combining: the passed date - with the LocalTime pair from the map.
        LocalDateTime open = LocalDateTime.of(date, range[0]);
        LocalDateTime close = LocalDateTime.of(date, range[1]);

        return !startZ.toLocalDateTime().isBefore(open) && !endZ.toLocalDateTime().isAfter(close);




    }
}

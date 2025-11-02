package com.pk.filer.wigellconernilu;

import java.time.Duration;
import java.time.LocalDateTime;

public class StandardPolicy implements PricePolicy {

    @Override
    public double calculate(Item item, LocalDateTime start, LocalDateTime end, Member member) {
        // Total tid i minuter (minst 1 minut som skydd)
        long totalMinutes = Duration.between(start, end).toMinutes();
        if (totalMinutes <= 0) {
            totalMinutes = 1;
        }

        // Fordon: timpris (påbörjad timme → runda upp)
        if (item instanceof Vehicle v) {
            long hours = totalMinutes / 60;
            if (totalMinutes % 60 != 0) {
                hours = hours + 1;          // runda upp
            }
            if (hours < 1) {
                hours = 1;                  // minst 1 timme
            }
            return hours * v.getHourlyRate();
        }

        // SportsGear: dygnspris (påbörjat dygn → runda upp)
        if (item instanceof SportsGear g) {
            int minutesPerDay = 60 * 24;
            long days = totalMinutes / minutesPerDay;
            if (totalMinutes % minutesPerDay != 0) {
                days = days + 1;            // runda upp
            }
            if (days < 1) {
                days = 1;                   // minst 1 dygn
            }
            return days * g.getDailyRate();
        }

        // Okänd typ
        return 0.0;
    }
}

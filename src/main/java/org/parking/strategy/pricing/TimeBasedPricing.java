package org.parking.strategy.pricing;

import org.parking.enums.VehicleType;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class TimeBasedPricing implements PricingStrategy {
    public static final LocalTime PEAK_START = LocalTime.of(8, 0);
    public static final LocalTime PEAK_END = LocalTime.of(17, 0);

    private boolean isPeak(LocalTime time) {
        return time.isAfter(PEAK_START) && time.isBefore(PEAK_END);
    }

    @Override
    public double calculateFee(VehicleType vehicleType, LocalDateTime entryTime, LocalDateTime exitTime) {
        long durationMinutes = Duration.between(entryTime, exitTime).toMinutes();
        long durationHours = (long) Math.ceil(durationMinutes / 60.0);

        int peakHours = 0;
        int nonPeakHours = 0;

        LocalDateTime cursor = entryTime.truncatedTo(ChronoUnit.MILLIS);

        for (int i = 0; i < durationHours; i++) {
            LocalTime hourStartTime = cursor.toLocalTime();
            if (isPeak(hourStartTime)) {
                peakHours++;
            } else {
                nonPeakHours++;
            }
        }

        double peakRate = switch (vehicleType) {
            case CAR -> 40.0;
            case BIKE -> 30.0;
        };
        double nonPeakRate = switch (vehicleType) {
            case CAR -> 30.0;
            case BIKE -> 20.0;
        };
        return peakRate * peakHours + nonPeakRate * nonPeakHours;
    }
}

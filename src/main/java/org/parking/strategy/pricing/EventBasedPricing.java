package org.parking.strategy.pricing;

import org.parking.enums.VehicleType;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Map;

public class EventBasedPricing implements PricingStrategy {

    private static final Map<VehicleType,Double>  EVENT_HOURLY_RATE = Map.of(
            VehicleType.CAR, 40.0,
            VehicleType.BIKE,30.0
    );
    @Override
    public double calculateFee(VehicleType vehicleType, LocalDateTime entryTime, LocalDateTime exitTime) {
        long durationHours = Duration.between(entryTime,exitTime).toMinutes();
        long hours  = (long)Math.ceil(durationHours/60.0);
        return EVENT_HOURLY_RATE.getOrDefault(vehicleType,0.0)*hours;
    }
}

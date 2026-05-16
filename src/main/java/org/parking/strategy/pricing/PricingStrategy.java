package org.parking.strategy.pricing;

import org.parking.enums.VehicleType;

import java.time.LocalDateTime;

public interface PricingStrategy {
   double calculateFee(VehicleType vehicleType, LocalDateTime entryTime,LocalDateTime exitTime);
}

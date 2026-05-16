package org.parking.factory;

import org.parking.model.Bike;
import org.parking.model.Car;
import org.parking.model.Vehicle;

public class VehicleFactory {
    public static Vehicle create(String vehicleType,String id)
    {
        return switch (vehicleType) {
            case "BIKE" -> new Bike(id);
            case "CAR" -> new Car(id);
            default -> throw new IllegalStateException("Unexpected value: " + vehicleType);
        };
    }
}

package org.parking.model;

import org.parking.enums.VehicleType;

public class Bike extends Vehicle{
    public Bike(String number) {
        super(number, VehicleType.BIKE);
    }
}

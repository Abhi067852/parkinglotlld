package org.parking.model;

import org.parking.enums.VehicleType;

public class Car extends Vehicle{
    public Car(String number){
        super(number, VehicleType.CAR);
    }
}

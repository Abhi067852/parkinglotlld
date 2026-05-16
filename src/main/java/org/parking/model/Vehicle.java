package org.parking.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.parking.enums.VehicleType;

@Getter
@RequiredArgsConstructor
@AllArgsConstructor
public class Vehicle {
    String number;
    VehicleType vehicleType;
}

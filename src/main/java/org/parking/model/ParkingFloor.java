package org.parking.model;


import lombok.AllArgsConstructor;
import lombok.Getter;
import org.parking.enums.VehicleType;

import java.util.HashMap;
import java.util.Map;

@Getter
@AllArgsConstructor

public class ParkingFloor {
    private String id;
    private final Map<String,ParkingSpot> spots  = new HashMap<>();

    public void addSpot(ParkingSpot spot) {
        spots.put(spot.getId(),spot);
    }

    public ParkingSpot findAvailableSpot(VehicleType vehicleType) {
        for (ParkingSpot spot : spots.values()) {
            if (spot.getAllowedType() == vehicleType && !spot.isOccupied()) {
                if(spot.tryOccupy())
                return spot;
                else{
                    return null;
                }
            }
        }
        return null;
    }

}

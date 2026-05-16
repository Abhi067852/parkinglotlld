package org.parking.model;

import org.parking.enums.GateType;
import org.parking.service.ParkingLot;

import java.time.LocalDateTime;

public class EntryGate extends Gate{
    public EntryGate(String id) {
        super(id);
    }


    @Override
    public GateType getGateType() {
        return GateType.Entry_GATE;
    }

    public Ticket parkVehicle(Vehicle vehicle, LocalDateTime entrytime) {
         return ParkingLot.getInstance().parkVehicle(vehicle,entrytime);
    }
}

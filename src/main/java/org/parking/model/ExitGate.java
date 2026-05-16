package org.parking.model;

import org.parking.enums.GateType;
import org.parking.enums.PaymentMode;
import org.parking.service.ParkingLot;

import java.time.LocalDateTime;

public class ExitGate extends Gate{
    public ExitGate(String id) {
        super(id);
    }

    @Override
    public GateType getGateType() {
        return GateType.EXIT_GATE;
    }

    public void unparkVehicle(String ticketId, PaymentMode paymentMode, LocalDateTime exitTime) {
        ParkingLot.getInstance().unparkVehicle(ticketId,exitTime,paymentMode);
    }

}

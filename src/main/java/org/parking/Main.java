package org.parking;

import org.parking.enums.PaymentMode;
import org.parking.enums.PricingStrategy;
import org.parking.enums.VehicleType;
import org.parking.factory.PricingStrategyFactory;
import org.parking.factory.VehicleFactory;
import org.parking.model.*;
import org.parking.service.ParkingLot;

import java.time.LocalDateTime;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ParkingLot parkingLot = ParkingLot.getInstance();
        EntryGate entryGate = new EntryGate("EG1");
        ExitGate exitGate = new ExitGate("EX1");
        parkingLot.setPricingStrategy(PricingStrategyFactory.get(PricingStrategy.TIME_BASED));
        ParkingFloor parkingFloor = new ParkingFloor("PF1");
        parkingFloor.addSpot(new ParkingSpot("F1S1", VehicleType.BIKE));
        parkingFloor.addSpot(new ParkingSpot("F1S2", VehicleType.CAR));
        parkingLot.addFloor(parkingFloor);
        System.out.println( "------------------------------");
        Vehicle car  = VehicleFactory.create(VehicleType.CAR.toString(),"UP16 1223 1232");
        LocalDateTime entrytime = LocalDateTime.now();
        Ticket ticket = entryGate.parkVehicle(car,entrytime);
        LocalDateTime exitTime = LocalDateTime.now().plusHours(2L);
        System.out.println("--------------------------------");
        exitGate.unparkVehicle(ticket.getId(), PaymentMode.CARD,exitTime);
        System.out.println("--------------------------------");

    }
}
package org.parking.service;

import lombok.Getter;
import lombok.Setter;
import org.parking.enums.PaymentMode;
import org.parking.enums.PricingStrategy;
import org.parking.factory.PaymentStrategyFactory;
import org.parking.factory.PricingStrategyFactory;
import org.parking.model.ParkingFloor;
import org.parking.model.ParkingSpot;
import org.parking.model.Ticket;
import org.parking.model.Vehicle;
import org.parking.strategy.payment.PaymentStrategy;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Getter
@Setter
public class ParkingLot {
    private static final ParkingLot INSTANCE = new ParkingLot();

    private final Map<String,ParkingFloor> floorMap = new HashMap<>();
    private final Map<String,Ticket> acitveTickets = new HashMap<>();

    private org.parking.strategy.pricing.PricingStrategy pricingStrategy;

    private ParkingLot() {
        this.pricingStrategy = PricingStrategyFactory.get(PricingStrategy.TIME_BASED);
    }

    public static ParkingLot getInstance() {
        return INSTANCE;
    }

    public void addFloor(ParkingFloor parkingFloor) {
        floorMap.put(parkingFloor.getId(),parkingFloor);
    }



    public Ticket parkVehicle(Vehicle vehicle, LocalDateTime localDateTime) {
        for(ParkingFloor parkingFloor: floorMap.values()) {
            ParkingSpot spot = parkingFloor.findAvailableSpot(vehicle.getVehicleType());
            if (spot != null) {
                String ticketId = UUID.randomUUID().toString();
                Ticket ticket = Ticket.builder()
                        .id(ticketId)
                        .entryTime(localDateTime)
                        .vehicleType(vehicle.getVehicleType())
                        .floorId(parkingFloor.getId())
                        .slotId(spot.getId())
                        .build();

                acitveTickets.put(ticketId,ticket);
                System.out.println("Vehicle Parked Ticket Id "+ ticketId);
                return ticket;
            }

        }
        System.out.println("No Parking spot available");
        return null;
    }

    public void unparkVehicle(String ticketId, LocalDateTime exitTime, PaymentMode paymentMode) {
        Ticket ticket = acitveTickets.get(ticketId);
        if(ticket==null) {
            System.out.println("Invalid ticket Id");
            return;
        }
        double fee =  pricingStrategy.calculateFee(ticket.getVehicleType(),ticket.getEntryTime(),exitTime);
        PaymentStrategy strategy = PaymentStrategyFactory.get(paymentMode);
        PaymentProcessor processor = new PaymentProcessor(strategy);
        boolean paid = processor.pay(ticket,fee);
        if(!paid) {
            System.out.println("Payment Unsuccessfull!!");
        }
        ParkingSpot spot = floorMap.get(ticket.getFloorId()).getSpots().get(ticket.getSlotId());
        spot.vacate();
        acitveTickets.remove(ticketId);
        System.out.println("Vehicke removed");
    }
}

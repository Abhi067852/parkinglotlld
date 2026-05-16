package org.parking.model;

import lombok.*;
import org.parking.enums.PaymentStatus;
import org.parking.enums.VehicleType;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@RequiredArgsConstructor
@AllArgsConstructor
public class Ticket {
    private String id;
    private LocalDateTime entryTime;
    private VehicleType vehicleType;
    private String floorId;
    private String slotId;
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

}

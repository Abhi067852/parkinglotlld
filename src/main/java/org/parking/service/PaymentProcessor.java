package org.parking.service;

import org.parking.enums.PaymentStatus;
import org.parking.model.Ticket;
import org.parking.strategy.payment.PaymentStrategy;

public class PaymentProcessor {
    private final PaymentStrategy paymentStrategy;

    public PaymentProcessor(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public boolean pay(Ticket ticket, double amount) {
        boolean status = paymentStrategy.processPayment(ticket,amount);
        if(status){
          ticket.setPaymentStatus(PaymentStatus.SUCCESS);
        }
        else {
            ticket.setPaymentStatus(PaymentStatus.FAILED);
        }
        return status;
    }
}

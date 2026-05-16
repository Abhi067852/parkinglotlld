package org.parking.strategy.payment;

import org.parking.model.Ticket;

public class CardStrategy implements PaymentStrategy {
    @Override
    public boolean processPayment(Ticket ticket, double amount) {
        System.out.println("Paid amount "+amount + "using card");
        return true;
    }
}

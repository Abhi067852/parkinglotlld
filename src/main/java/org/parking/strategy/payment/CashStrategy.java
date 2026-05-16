package org.parking.strategy.payment;

import org.parking.model.Ticket;

public class CashStrategy implements PaymentStrategy {
    @Override
    public boolean processPayment(Ticket ticket, double amount) {
        System.out.println("Paid amount "+amount + "using Cash");
        return true;
    }
}

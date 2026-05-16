package org.parking.strategy.payment;

import org.parking.model.Ticket;

public interface PaymentStrategy {
boolean processPayment(Ticket ticket, double amount);
}

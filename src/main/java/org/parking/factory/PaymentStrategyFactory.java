package org.parking.factory;

import org.parking.enums.PaymentMode;
import org.parking.strategy.payment.CardStrategy;
import org.parking.strategy.payment.CashStrategy;
import org.parking.strategy.payment.PaymentStrategy;
import org.parking.strategy.payment.UPIStrategy;

public class PaymentStrategyFactory {
    public static PaymentStrategy get(PaymentMode paymentMode) {
        return switch (paymentMode) {
            case UPI -> new UPIStrategy();
            case CARD -> new CardStrategy();
            case CASH -> new CashStrategy();
        };

    }
}

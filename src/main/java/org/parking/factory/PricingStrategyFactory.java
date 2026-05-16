package org.parking.factory;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.parking.strategy.pricing.EventBasedPricing;
import org.parking.strategy.pricing.PricingStrategy;
import org.parking.strategy.pricing.TimeBasedPricing;

@AllArgsConstructor
@Getter
public class PricingStrategyFactory {

    public static PricingStrategy get(org.parking.enums.PricingStrategy pricingStrategy) {
        return switch (pricingStrategy) {
            case EVENT_BASED -> new EventBasedPricing();
            default -> new TimeBasedPricing();
        };

    }
}

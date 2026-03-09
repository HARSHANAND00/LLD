package ParkingLot.Factory;

import ParkingLot.Strategy.Pricing.EventBasedPricingStrategy;
import ParkingLot.Strategy.Pricing.PricingStrategy;
import ParkingLot.enums.PaymentStrategyType;

import static ParkingLot.enums.PaymentStrategyType.EVENT_BASED;

public class PricingStrategyFactory {
    public PricingStrategy get(PaymentStrategyType paymentStrategyType){
        switch (paymentStrategyType){
            case EVENT_BASED:
                return new EventBasedPricingStrategy();
            default:
                return new EventBasedPricingStrategy();
        }
    }
}

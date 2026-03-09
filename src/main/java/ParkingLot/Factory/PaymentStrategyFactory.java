package ParkingLot.Factory;

import ParkingLot.Strategy.Payment.CardPayment;
import ParkingLot.Strategy.Payment.CashPayment;
import ParkingLot.Strategy.Payment.PaymentStrategy;
import ParkingLot.Strategy.Payment.UPI;
import ParkingLot.enums.PaymentMode;

public class PaymentStrategyFactory {
    public static PaymentStrategy get(PaymentMode mode) {
        return switch (mode) {
            case CASH -> new CashPayment();
            case UPI -> new UPI();
            case CARD -> new CardPayment();
        };
    }
}

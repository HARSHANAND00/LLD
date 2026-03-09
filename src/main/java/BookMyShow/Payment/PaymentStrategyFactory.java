package BookMyShow.Payment;


import BookMyShow.enums.PaymentType;

public class PaymentStrategyFactory {

    public static PaymentStrategy getStrategy(PaymentType type) {

        if (type == null) {
            throw new IllegalArgumentException("Payment type cannot be null");
        }

        return switch (type) {
            case UPI -> new UpiPaymentStrategy("user@upi");
            case CARD -> new CardPaymentStrategy("4111-1111-1111-1111");
        };
    }
}

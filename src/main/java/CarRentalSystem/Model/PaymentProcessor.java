package CarRentalSystem.Model;

import CarRentalSystem.Strategy.PaymentStrategy;

public class PaymentProcessor {
    private final PaymentStrategy strategy;

    public PaymentProcessor(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public boolean pay(Booking booking) {
        return strategy.pay(booking);
    }
}

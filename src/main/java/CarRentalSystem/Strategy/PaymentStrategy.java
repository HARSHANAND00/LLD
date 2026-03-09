package CarRentalSystem.Strategy;

import CarRentalSystem.Model.Booking;

public interface PaymentStrategy {
    boolean pay(Booking booking);
}
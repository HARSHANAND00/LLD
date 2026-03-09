package BookMyShow.Payment;

import BookMyShow.model.Booking;

public interface PaymentStrategy {
    boolean pay(Booking booking);
}
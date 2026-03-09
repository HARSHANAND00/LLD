package CarRentalSystem.Strategy;

import CarRentalSystem.Model.Booking;

public class CashPayment implements PaymentStrategy {
    @Override
    public boolean pay(Booking booking) {
        System.out.println("CashPayment: user will pay cash for booking " + booking.getBookingId());
        return true;
    }
}
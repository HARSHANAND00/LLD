package CarRentalSystem.Strategy;

import CarRentalSystem.Model.Booking;

public class CardPayment implements PaymentStrategy{
    public boolean pay(Booking booking) {
        System.out.println("CardPayment: charging card for booking " + booking.getBookingId());
        return true;
    }
}

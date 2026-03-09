package BookMyShow.Payment;


import BookMyShow.model.Booking;

public class UpiPaymentStrategy implements PaymentStrategy {

    private final String upiId;

    public UpiPaymentStrategy(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public boolean pay(Booking booking) {
        System.out.println(
                "Paying ₹" + booking.getAmount() +
                        " for booking " + booking.getBookingId() +
                        " via UPI: " + upiId
        );
        return true;
    }
}
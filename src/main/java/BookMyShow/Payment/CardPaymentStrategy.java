package BookMyShow.Payment;


import BookMyShow.model.Booking;

public class CardPaymentStrategy implements PaymentStrategy {

    private final String cardNumber;

    public CardPaymentStrategy(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(Booking booking) {
        System.out.println(
                "Paying ₹" + booking.getAmount() +
                        " for booking " + booking.getBookingId() +
                        " using Card: " + cardNumber
        );
        return true;
    }
}
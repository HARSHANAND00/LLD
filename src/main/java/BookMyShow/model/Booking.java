package BookMyShow.model;

import BookMyShow.enums.BookingStatus;
import BookMyShow.enums.PaymentType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;
@AllArgsConstructor
@ToString
@Getter
@Setter
public class Booking {
    private final String bookingId;
    private final String showId;
    private final String UserId;
    private final List<String> seatId;
    private BookingStatus bookingStatus;
    private PaymentType paymentType;
    private double amount;
    private final String theaterId;
}

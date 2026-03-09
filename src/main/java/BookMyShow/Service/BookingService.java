package BookMyShow.Service;

import BookMyShow.LockProvider.InMemoryLockProvider;
import BookMyShow.LockProvider.LockProvider;
import BookMyShow.Payment.PaymentStrategy;
import BookMyShow.Payment.PaymentStrategyFactory;
import BookMyShow.Repository.BookingRepository;
import BookMyShow.enums.BookingStatus;
import BookMyShow.enums.PaymentType;
import BookMyShow.model.Booking;
import BookMyShow.model.Seat;
import BookMyShow.model.Show;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final LockProvider lockProvider;

    private static final long TTL = 5000L; // 5 seconds

    public Booking createBooking(String userId, Show show, List<String> seatIds) {

        // 1. Lock all seats
        for (String seatId : seatIds) {
            String key = show.getId() + ":" + seatId;
            if (!lockProvider.tryLock(key, userId, TTL)) {
                throw new RuntimeException("Seat " + seatId + " is temporarily unavailable");
            }
        }

        // 2. Calculate total price
        double totalPrice = 0.0;
        for (Seat seat : show.getSeats()) {
            if (seatIds.contains(seat.getId())) {
                totalPrice += seat.getPrice();
            }
        }

        // 3. Create booking object
        Booking booking = new Booking(
                UUID.randomUUID().toString(),
                show.getId(),
                userId,
                seatIds,
                BookingStatus.CREATED,
                null, // paymentType will be set later
                totalPrice,
                show.getTheatre().getId()
        );

        // 4. Save booking
        bookingRepository.save(booking);
        System.out.println("Booking created: " + booking.getBookingId());

        return booking;
    }

    public void confirmBooking(Booking booking, PaymentType paymentType) {

        if (booking.getBookingStatus() != BookingStatus.CREATED) {
            throw new IllegalStateException("Booking is not in a valid state for confirmation");
        }

        // 1. Validate locks
        for (String seatId : booking.getSeatId()) {
            String key = booking.getShowId() + ":" + seatId;
            if (lockProvider.isLockExpired(key) ||
                    !lockProvider.isLockedBy(key, booking.getUserId())) {
                throw new IllegalStateException("Seat lock expired for seat: " + seatId);
            }
        }

        // 2. Do payment
        booking.setPaymentType(paymentType);
        PaymentStrategy strategy =
                PaymentStrategyFactory.getStrategy(booking.getPaymentType());
        boolean paid = strategy.pay(booking);

        if (!paid) {
            throw new RuntimeException("Payment failed for booking " + booking.getBookingId());
        }

        // 3. Unlock seats after successful payment
        for (String seatId : booking.getSeatId()) {
            String key = booking.getShowId() + ":" + seatId;
            lockProvider.unlock(key);
        }

        // 4. Mark booking confirmed
        booking.setBookingStatus(BookingStatus.CONFIRMED);
        bookingRepository.update(booking.getBookingId(), booking);

        System.out.println("Booking confirmed: " + booking.getBookingId());
    }

}

package BookMyShow.Repository;

import BookMyShow.model.Booking;

import java.util.*;

public class BookingRepository {

    private final Map<String, Booking> bookingStore = new HashMap<>();

    // CREATE
    public void save(Booking booking) {
        bookingStore.put(booking.getBookingId(), booking);
    }

    // READ - by id
    public Booking getById(String bookingId) {
        return bookingStore.get(bookingId);
    }

    // READ - all
    public List<Booking> getAll() {
        return new ArrayList<>(bookingStore.values());
    }

    // UPDATE
    public boolean update(String bookingId, Booking updatedBooking) {
        if (!bookingStore.containsKey(bookingId)) {
            return false;
        }
        bookingStore.put(bookingId, updatedBooking);
        return true;
    }

    // DELETE
    public boolean delete(String bookingId) {
        return bookingStore.remove(bookingId) != null;
    }
}

package CarRentalSystem.Repo;

import CarRentalSystem.Model.Booking;

import java.awt.print.Book;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class BookingRepository {
     private final ConcurrentMap<String, Booking> bookings= new ConcurrentHashMap<>();

     public void addBooking(Booking booking){
        bookings.put(booking.getBookingId(),booking);
     }
     public Booking getBooking(String bookingId){
         return bookings.get(bookingId);
     }
}

package BookMyShow;

import BookMyShow.LockProvider.*;
import BookMyShow.Repository.*;
import BookMyShow.Service.*;
import BookMyShow.enums.*;
import BookMyShow.model.*;

import java.util.*;
import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) throws Exception {

        // Repositories
        TheatreRepository theatreRepo = new TheatreRepository();
        MovieRepository movieRepo = new MovieRepository();
        ShowRepository showRepo = new ShowRepository();
        BookingRepository bookingRepo = new BookingRepository();

        // Lock Provider
        LockProvider lockProvider = new InMemoryLockProvider();

        // Services
        TheatreService theatreService = new TheatreService(theatreRepo);
        MovieService movieService = new MovieService(movieRepo);
        ShowService showService = new ShowService(showRepo);
        BookingService bookingService = new BookingService( bookingRepo,lockProvider);

        // Create Theatre & Screen
        Theatre theatre = theatreService.createTheatre("t1", "PVR Phoenix");
        Screen screen = new Screen("s1");
        theatre.addScreen( screen);

        // Add Seats
        for (int i = 1; i <= 8; i++) {
            screen.addSeat(
                    new RegularSeat("A" + i, 150));
        }
        screen.addSeat(new ReclinerSeat("R1", 300));
        screen.addSeat( new ReclinerSeat("R2", 300));

        // Create Movie
        Movie movie = movieService.createMovie("m1", "Interstellar", 169);

        // Schedule Show
        Calendar cal = Calendar.getInstance();
        cal.set(2025, Calendar.JULY, 17, 18, 30, 0);
        Date start = cal.getTime();

        cal.add(Calendar.HOUR, 3); // movie duration buffer
        Date end = cal.getTime();
        Show show =showService.createShow(
                "show1",     // id
                "m1",        // movie id or title (as per your design)
                start,       // startDate
                end,         // endDate
                theatre,     // Theatre object
                screen       // Screen object
        );

        // Demo 1: Search shows
        System.out.println("=== Demo 1: Search Shows ===");
        showService.getShowsByMovieTitle("Interstellar")
                .forEach(System.out::println);

        // Demo 2: Normal Booking
        System.out.println("\n=== Demo 2: User1 books seats ===");
        Booking b1 = bookingService.createBooking(
                "user1", show, List.of("A1", "A2"));
        bookingService.confirmBooking(b1, PaymentType.CARD);

        // Demo 3: Concurrent booking conflict
        System.out.println("\n=== Demo 3: Concurrent booking ===");
        ExecutorService ex = Executors.newFixedThreadPool(2);

        ex.submit(() -> {
            try {
                Booking b = bookingService.createBooking(
                        "user2", show, List.of("A3"));
                Thread.sleep(1000);
                bookingService.confirmBooking(b, PaymentType.UPI);
            } catch (Exception e) {
                System.out.println("user2 failed: " + e.getMessage());
            }
        });

        ex.submit(() -> {
            try {
                Booking b = bookingService.createBooking(
                        "user3", show, List.of("A3"));
                Thread.sleep(1000);
                bookingService.confirmBooking(b, PaymentType.CARD);
            } catch (Exception e) {
                System.out.println("user3 failed: " + e.getMessage());
            }
        });

        ex.shutdown();
        ex.awaitTermination(10, TimeUnit.SECONDS);

        // Demo 4: TTL Expiry
        System.out.println("\n=== Demo 4: TTL Expiry ===");
        Booking b4 = bookingService.createBooking(
                "user4", show, List.of("A4"));
        System.out.println("user4 booked but didn’t pay");

        Thread.sleep(6000); // TTL = 5s

        Booking b5 = bookingService.createBooking(
                "user5", show, List.of("A4"));
        System.out.println("user5 booked after TTL");

        try {
            bookingService.confirmBooking(b4, PaymentType.UPI);
        } catch (Exception e) {
            System.out.println("user4 payment failed: " + e.getMessage());
        }
    }
}

package CarRentalSystem.Service;

import CarRentalSystem.Model.*;
import CarRentalSystem.Repo.BookingRepository;
import CarRentalSystem.Repo.BranchRepository;
import CarRentalSystem.Strategy.BookingStrategy;
import CarRentalSystem.Strategy.PaymentStrategy;
import CarRentalSystem.Strategy.PricingStrategy;

import java.time.LocalDateTime;
import java.util.List;

public class BookingService {

    private static volatile BookingService INSTANCE;

    private final BranchRepository branchRepository;
    private final BookingRepository bookingRepository;
    private final BookingStrategy bookingStrategy;
    private final PricingStrategy pricingStrategy;
    private final VehicleFactory vehicleFactory;

    private BookingService(BranchRepository branchRepository,
                           BookingRepository bookingRepository,
                           BookingStrategy bookingStrategy,
                           PricingStrategy pricingStrategy,
                           VehicleFactory vehicleFactory) {
        this.branchRepository = branchRepository;
        this.bookingRepository = bookingRepository;
        this.bookingStrategy = bookingStrategy;
        this.pricingStrategy = pricingStrategy;
        this.vehicleFactory = vehicleFactory;
    }

    public static BookingService getInstance(BranchRepository branchRepo,
                                             BookingRepository bookingRepo,
                                             PricingStrategy pricingStrategy,
                                             BookingStrategy bookingStrategy,
                                             VehicleFactory vehicleFactory) {

        if (INSTANCE == null) {
            synchronized (BookingService.class) {
                if (INSTANCE == null) {
                    INSTANCE = new BookingService(branchRepo, bookingRepo, bookingStrategy, pricingStrategy, vehicleFactory);
                }
            }
        }
        return INSTANCE;
    }


    /** THREAD SAFE booking function */
    public synchronized Booking BookVehicle(VehicleType vehicleType,
                                            String pickUpBranchId,
                                            String dropBranchId,
                                            double distanceKm,
                                            LocalDateTime startTime,
                                            LocalDateTime endTime,
                                            PaymentStrategy paymentStrategy,
                                            User user) {

        Branch branch = branchRepository.getBranchById(pickUpBranchId);

        if (branch == null) {
            System.out.println("❌ Branch not found: " + pickUpBranchId);
            return null;
        }

        List<Vehicle> vehicleList = branch.getVehicles().get(vehicleType);

        if (vehicleList == null || vehicleList.isEmpty()) {
            System.out.println("❌ No vehicles available of type: " + vehicleType);
            return null;
        }

        Vehicle candidate = bookingStrategy.bookVehicle(vehicleList);

        if (candidate == null) {
            System.out.println("❌ No free vehicle available under strategy");
            return null;
        }

        // Atomic attempt to book
        boolean locked = candidate.tryOccupy();
        if (!locked) {
            System.out.println("⚠ Vehicle already taken by another thread: " + candidate);
            return null;
        }

        Booking booking = new Booking(candidate, user, pickUpBranchId, dropBranchId, startTime, endTime);
        bookingRepository.addBooking(booking);

        PaymentProcessor paymentProcessor = new PaymentProcessor(paymentStrategy);

        boolean paid = paymentProcessor.pay(booking);
        if (!paid) {
            candidate.release();
            System.out.println("❌ Payment failed — Booking rolled back.");
            return null;
        }

        System.out.println("✅ Booking confirmed: " + booking.getBookingId());
        return booking;
    }


    public synchronized boolean returnVehicle(String bookingId) {
        Booking booking = bookingRepository.getBooking(bookingId);

        if (booking == null) return false;

        Vehicle v = booking.getVehicle();
        v.release();
        booking.setStatus(BookingStatus.COMPLETED);

        System.out.println("🔄 Returned: " + bookingId);
        return true;
    }
}

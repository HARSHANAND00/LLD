package CarRentalSystem;

import CarRentalSystem.Model.*;
import CarRentalSystem.Model.VehicleFactory;
import CarRentalSystem.Repo.BookingRepository;
import CarRentalSystem.Repo.BranchRepository;
import CarRentalSystem.Service.BookingService;
import CarRentalSystem.Strategy.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

class Main {

    public static void main(String[] args) throws InterruptedException {

        BranchRepository branchRepo = new BranchRepository();
        BookingRepository bookingRepo = new BookingRepository();

        // Setup Branch & Vehicles
        Branch b1 = new Branch("B1", "Bangalore");

        VehicleFactory factory = new VehicleFactory();
        b1.addVehicle(factory.createVehicle(VehicleType.SEDAN, "KA-01-0001", "Honda City", 10, 0.5));
        b1.addVehicle(factory.createVehicle(VehicleType.SEDAN, "KA-01-0002", "Hyundai Verna", 9, 0.45));
        branchRepo.addBranch(b1);

        // Strategies
        PricingStrategy pricingStrategy = new DistanceBasedPricing();
        BookingStrategy bookingStrategy = new CheapBookingStrategy();

        BookingService service = BookingService.getInstance(
                branchRepo, bookingRepo, pricingStrategy, bookingStrategy, factory);


        // Simulate Concurrent Bookings
        int threadCount = 10;
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);

        List<Callable<String>> tasks = new ArrayList<>();

        for (int i = 0; i < threadCount; i++) {
            int userIndex = i;
            tasks.add(() -> {
                User user = new User("U" + userIndex, "User-" + userIndex);
                PaymentStrategy paymentStrategy = (userIndex % 2 == 0) ? new CardPayment() : new CashPayment();
                LocalDateTime start = LocalDateTime.now();
                LocalDateTime end = start.plusHours(2);

                Booking booking = service.BookVehicle(
                        VehicleType.SEDAN, "B1", "B1", 10.0, start, end, paymentStrategy, user);

                return (booking != null)
                        ? "✔ SUCCESS → " + user.getName() + " booked " + booking.getVehicle()
                        : "❌ FAILED → " + user.getName();
            });
        }

        List<Future<String>> responses = executor.invokeAll(tasks);

        for (Future<String> result : responses) {
            try {
                System.out.println(result.get());
            } catch (ExecutionException e) {
                e.printStackTrace();
            }
        }

        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("\n🚗 Simulation Complete.");
    }
}

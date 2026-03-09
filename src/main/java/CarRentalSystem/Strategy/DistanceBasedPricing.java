package CarRentalSystem.Strategy;

import CarRentalSystem.Model.Vehicle;

import java.time.Duration;
import java.time.LocalDateTime;

public class DistanceBasedPricing implements PricingStrategy{

    @Override
    public double calculatePrice(Vehicle vehicle, LocalDateTime start, LocalDateTime end, double distanceKm) {
        long hours = Math.max(1, Duration.between(start, end).toHours());
        return hours * vehicle.getPricePerHour() + distanceKm * vehicle.getPricePerKm();
    }
}

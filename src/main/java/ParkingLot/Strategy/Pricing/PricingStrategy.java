package ParkingLot.Strategy.Pricing;

import ParkingLot.enums.VehicleType;

import java.time.LocalDateTime;

public interface PricingStrategy {
    double calculatePrice(VehicleType vehicleType, LocalDateTime entryTime,LocalDateTime exitTime);
}

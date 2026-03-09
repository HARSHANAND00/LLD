package ParkingLot.Strategy.Pricing;

import ParkingLot.enums.VehicleType;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class EventBasedPricingStrategy implements PricingStrategy{
    private static final Map<VehicleType, Integer> EVENT_PRICING_HOURLY = Map.of(
            VehicleType.CAR, 50,
            VehicleType.BIKE, 30,
            VehicleType.TRUCK, 70
    );
    public double calculatePrice(VehicleType vehicleType, LocalDateTime entryTime, LocalDateTime exitTime) {
        double totalMinutes= Duration.between(entryTime,exitTime).toMinutes();
        long hours = (long) Math.ceil(totalMinutes / 60.0);
        return hours * EVENT_PRICING_HOURLY.get(vehicleType);
    }
}

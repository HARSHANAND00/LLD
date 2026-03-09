package CarRentalSystem.Strategy;

import CarRentalSystem.Model.Vehicle;

import java.util.Comparator;
import java.util.List;

public class CheapBookingStrategy implements BookingStrategy {

    @Override
    public Vehicle bookVehicle(List<Vehicle> vehicleList) {
        return vehicleList.stream().filter(vehicle -> !vehicle.isBooked()).min(Comparator.comparingDouble((v)->v.getPricePerHour()+v.getPricePerKm())).orElse(null);
    }
}

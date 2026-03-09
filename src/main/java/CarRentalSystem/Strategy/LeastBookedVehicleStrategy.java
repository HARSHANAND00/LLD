package CarRentalSystem.Strategy;

import CarRentalSystem.Model.Vehicle;

import java.util.Comparator;
import java.util.List;

public class LeastBookedVehicleStrategy implements BookingStrategy{

    @Override
    public Vehicle bookVehicle(List<Vehicle> vehicleList) {
        return vehicleList.stream().filter((v)->v.isBooked()).min(Comparator.comparingInt((v)->v.getBookingCount())).orElse(null);
    }
}

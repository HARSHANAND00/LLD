package CarRentalSystem.Strategy;

import CarRentalSystem.Model.Vehicle;

import java.util.List;

public interface BookingStrategy {
    public Vehicle bookVehicle(List<Vehicle> vehicleList);
}


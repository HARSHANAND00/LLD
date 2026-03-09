package CarRentalSystem.Model;

public class VehicleFactory {

    public Vehicle createVehicle(VehicleType type, String licensePlate, String model, double pricePerHour, double pricePerKm) {
        switch (type) {
            case SEDAN:
                return new Sedan(licensePlate, model, pricePerHour, pricePerKm);
            case SUV:
                return new SUV(licensePlate, model, pricePerHour, pricePerKm);
            default:
                throw new IllegalArgumentException("Unknown type: " + type);
        }
    }
}

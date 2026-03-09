package CarRentalSystem.Model;

public class SUV extends Vehicle{
    public SUV(String licensePlate, String model, double pricePerHour, double pricePerKm) {
        super(licensePlate, VehicleType.SUV, pricePerHour, pricePerKm,model);
    }
}

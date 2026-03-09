package CarRentalSystem.Model;

public class Sedan extends Vehicle{

    public Sedan(String licensePlate, String model, double pricePerHour, double pricePerKm) {
        super(licensePlate,VehicleType.SEDAN, pricePerHour, pricePerKm,model);
    }
}

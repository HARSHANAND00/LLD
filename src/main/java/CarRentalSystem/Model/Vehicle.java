package CarRentalSystem.Model;

import lombok.Getter;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
@Getter
public class Vehicle {
    private final String licensePlate;
    private final VehicleType vehicleType;
    private  final double pricePerHour;
    private final double pricePerKm;
    private final AtomicBoolean isBooked = new AtomicBoolean(false);
    private final AtomicInteger bookingCount= new AtomicInteger(0);
    private String Model;
    public Vehicle(String licensePlate,VehicleType vehicleType,double pricePerHour,double pricePerKm,String Model){
        this.licensePlate=licensePlate;
        this.vehicleType=vehicleType;
        this.pricePerHour=pricePerHour;
        this.pricePerKm=pricePerKm;
        this.Model=Model;
    }
    public boolean tryOccupy(){
        boolean success = isBooked.compareAndSet(false,true);
        if(success){
            bookingCount.incrementAndGet();
        }
        return success;
    }
    public void release() {
        isBooked.set(false);
    }

    public boolean isBooked() {
        return isBooked.get();
    }

    public int getBookingCount() {
        return bookingCount.get();
    }
}

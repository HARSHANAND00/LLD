package ParkingLot.Factory;

import ParkingLot.enums.VehicleType;
import ParkingLot.model.Bike;
import ParkingLot.model.Car;
import ParkingLot.model.Truck;
import ParkingLot.model.Vehicle;

public class VehicleFactory {
    public static Vehicle create(String number,VehicleType type){
        switch (type) {
            case CAR:
                return new Car(number);
            case BIKE:
                return new Bike(number);
            case TRUCK:
                return new Truck(number);
            default:
                return new Bike(number);
        }
    }
}

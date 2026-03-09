package ParkingLot.model;

import ParkingLot.enums.VehicleType;
import lombok.Getter;

@Getter
public abstract class Vehicle {
    String number;
    VehicleType type;

    public Vehicle(String number, VehicleType vehicleType) {
        this.number=number;
        this.type=vehicleType;
    }
}

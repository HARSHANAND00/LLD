package ParkingLot.model;

import ParkingLot.enums.VehicleType;
import lombok.Getter;

import java.util.HashMap;
import java.util.Map;
@Getter
public class ParkingFloor {
    public final Map<String, ParkingSpot> spots = new HashMap<>();
    public final String id;
    public ParkingFloor(String id){
        this.id=id;
    }
    public void addSpot(ParkingSpot parkingSpot){
        spots.put(parkingSpot.getId(),parkingSpot);
    }
    public ParkingSpot findSpots(Vehicle vehicle){
        for(Map.Entry<String ,ParkingSpot> spot: spots.entrySet()){
            if(spot.getValue().getVehicleType() == vehicle.getType() && spot.getValue().tryOccupy()){
                return spot.getValue();
            }
        }
        return null;
    }
}

package ParkingLot.model;

import ParkingLot.enums.VehicleType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.concurrent.atomic.AtomicBoolean;
@Getter
@Setter
@RequiredArgsConstructor
public class ParkingSpot {
    private final String id;
    private final VehicleType vehicleType;
    private final  AtomicBoolean isOccupied= new AtomicBoolean();

    boolean tryOccupy(){
        return isOccupied.compareAndSet(false,true);
    }
    public void vacate(){
        isOccupied.set(false);
    }
    public boolean isOccupied(){
        return this.isOccupied.get();
    }
}

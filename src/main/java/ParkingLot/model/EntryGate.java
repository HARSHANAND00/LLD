package ParkingLot.model;

import ParkingLot.enums.GateTypes;
import ParkingLot.service.ParkingLot;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
public class EntryGate extends Gate{
    String id;
    @Override
    public GateTypes getType() {
        return GateTypes.ENTRY;
    }
    public Ticket ParkVehicle(Vehicle vehicle, LocalDateTime entryTime){
        return ParkingLot.getInstance().parkVehicle(vehicle,entryTime);
    }
}

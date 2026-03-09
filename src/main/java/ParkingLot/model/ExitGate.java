package ParkingLot.model;

import ParkingLot.enums.GateTypes;
import ParkingLot.enums.PaymentMode;
import ParkingLot.service.ParkingLot;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
public class ExitGate extends Gate{
    String id;
    @Override
    public GateTypes getType() {
        return GateTypes.EXIT;
    }
    public void unParkVehicle(String ticketId, LocalDateTime exitTime, PaymentMode paymentMode){
        ParkingLot.getInstance().unParkVehicle(ticketId,exitTime,paymentMode);
        return;
    }
}

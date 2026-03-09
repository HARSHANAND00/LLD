package ParkingLot.model;

import ParkingLot.enums.GateTypes;

public abstract class Gate {
    String id;
    public abstract GateTypes getType();
}

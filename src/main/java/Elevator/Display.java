package Elevator;

public class Display {

    int floorId;
    Direction direction;
    int elevatorCarId;

    Display(int elevatorCarId) {
        this.elevatorCarId = elevatorCarId;
    }

    public void Display(int floorId, Direction direction) {
        this.floorId = floorId;
        this.direction = direction;
        System.out.println("[Elevator-" + elevatorCarId + "] Moving → Floor " +
                floorId + " | Direction: " + direction);
    }
}

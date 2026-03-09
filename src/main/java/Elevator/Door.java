package Elevator;

public class Door {

    int elevatorCarId;

    Door(int elevatorCarId) {
        this.elevatorCarId = elevatorCarId;
    }

    void openDoor() {
        System.out.println("[Elevator-" + elevatorCarId + "] Door Opening");
    }

    void closeDoor() {
        System.out.println("[Elevator-" + elevatorCarId + "] Door Closing");
    }
}

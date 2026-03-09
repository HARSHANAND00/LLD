package Elevator;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ElevatorCar {
    int id;
    int currentFloor = 0;
    Direction direction = Direction.UP;
    InternalButton internalButton;
    State state = State.Idle;
    Door door;
    Display display;

    private void log(String msg) {
        System.out.println("[" + LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")) +
                "][Elevator-" + id + "] " + msg);
    }

    public ElevatorCar(int id) {
        this.id = id;
        this.internalButton = new InternalButton(this);
        this.door = new Door(id);
        this.display = new Display(id);
    }

    public void setDisplay() {
        display.Display(this.currentFloor, this.direction);
    }

    void InternalRequest(int floor) {
        internalButton.submitRequestToDispatcher(floor);
    }

    boolean moveElevator(int floor) {
        state = State.Moving;
        log("Moving from floor " + currentFloor + " → " + floor + " direction=" + direction);

        if (direction == Direction.UP) {
            for (int i = currentFloor + 1; i <= floor; i++) {
                currentFloor = i;
                setDisplay();
            }
        } else {
            for (int i = currentFloor - 1; i >= floor; i--) {
                currentFloor = i;
                setDisplay();
            }
        }

        log("Arrived at floor " + floor);
        door.openDoor();
        door.closeDoor();

        state = State.Idle;
        log("Elevator Idle");

        return true;
    }
}

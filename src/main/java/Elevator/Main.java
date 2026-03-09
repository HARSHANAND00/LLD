package Elevator;

import Elevator.*;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String args[]) throws InterruptedException {

        List<Floor> floorList = new ArrayList<>();
        floorList.add(new Floor(1));
        floorList.add(new Floor(2));
        floorList.add(new Floor(3));
        floorList.add(new Floor(4));
        floorList.add(new Floor(5));

        Building building = new Building(floorList);

        ElevatorCreator creator = new ElevatorCreator();

        ElevatorController e1 = ElevatorCreator.elevatorControllerList.get(0);
        ElevatorController e2 = ElevatorCreator.elevatorControllerList.get(1);

        Thread.sleep(500);

        // External Requests Example
        e1.submitExternalRequest(3, Direction.UP);
        e2.submitExternalRequest(5, Direction.DOWN);

        Thread.sleep(1000);

        // Internal Requests Example
        e1.submitInternalRequest(4);
        e2.submitInternalRequest(1);

        Thread.sleep(1000);

        // More requests arriving dynamically
        e1.submitExternalRequest(2, Direction.UP);
        e2.submitExternalRequest(4, Direction.DOWN);
    }
}

package Elevator;

import java.util.ArrayList;
import java.util.List;

public class InternalDispatcher {
    public static List<ElevatorController> elevatorControllerList = ElevatorCreator.elevatorControllerList;

    public static void submitInternalRequest(int floor, ElevatorCar elevatorCar) {
        for (ElevatorController controller : elevatorControllerList) {
            if (controller.elevatorCar == elevatorCar) {
                controller.submitInternalRequest(floor);
                return;
            }
        }
    }
}
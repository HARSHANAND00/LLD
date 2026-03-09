package Elevator;

import java.util.ArrayList;
import java.util.List;

public class ExternalDispatcher {
    public static List<ElevatorController> elevatorControllerList=ElevatorCreator.elevatorControllerList;

    public static void submitExternalRequest(int floorId,Direction direction){
        for(ElevatorController elevatorController :elevatorControllerList){
            if(elevatorController.elevatorCar.id %2==1 && floorId%2==1) {
                elevatorController.submitExternalRequest(floorId,direction);
            }
            else if(elevatorController.elevatorCar.id %2==0 && floorId%2==0){
                elevatorController.submitExternalRequest(floorId,direction);
            }
        }
    }
}

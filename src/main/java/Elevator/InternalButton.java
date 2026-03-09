package Elevator;

public class InternalButton {
    public static int[] buttons = new int[]{1,2,3,4,5,6,7,8,9,10};
    ElevatorCar elevatorCar;
    InternalButton(ElevatorCar elevatorCar){
        this.elevatorCar=elevatorCar;
    }
    public void submitRequestToDispatcher(int floor){
        InternalDispatcher.submitInternalRequest(floor,this.elevatorCar);
    }
}

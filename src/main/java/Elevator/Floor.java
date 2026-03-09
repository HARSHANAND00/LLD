package Elevator;

public class Floor {
    int floorNumber;
    public Floor(int floorNumber){
        this.floorNumber = floorNumber;
    }
    public void pressButton(Direction direction) {

        ExternalDispatcher.submitExternalRequest(floorNumber, direction);
    }
}

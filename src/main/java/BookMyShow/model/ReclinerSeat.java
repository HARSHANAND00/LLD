package BookMyShow.model;

import BookMyShow.enums.SeatType;

public class ReclinerSeat extends Seat{
    public ReclinerSeat(String id, double price){
        super(id,price);
    }
    public SeatType seatType(){
        return SeatType.RECLINER;
    }
}

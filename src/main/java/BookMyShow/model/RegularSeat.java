package BookMyShow.model;

import BookMyShow.enums.SeatType;

public class RegularSeat extends Seat {
    public RegularSeat(String id, double price){
        super(id,price);
    }
    public SeatType seatType(){
        return SeatType.REGULAR;
    }
}

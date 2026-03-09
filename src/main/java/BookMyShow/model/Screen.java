package BookMyShow.model;

import lombok.Getter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Getter
public class Screen {
    private final String id;
    private final HashMap<String, Seat> seats= new HashMap<>();

    public Screen(String id){
        this.id=id;
    }

    public void addSeat( Seat seat){
        seats.put(seat.getId(),seat);
    }

    public List<Seat> getSeat(){
        return new ArrayList<>(seats.values());
    }
}

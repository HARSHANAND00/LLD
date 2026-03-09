package BookMyShow.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Date;
import java.util.List;

@Getter
@AllArgsConstructor
public class Show {
    private final String id;
    private final String movie;
    private  final Date startDate;
    private final Date endDate;
    private  final Theatre Theatre;
    private  final Screen screen;

    public List<Seat> getSeats(){
        return screen.getSeat();
    }

}

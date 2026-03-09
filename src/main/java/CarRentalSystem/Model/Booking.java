package CarRentalSystem.Model;

import lombok.Getter;
import lombok.Setter;

import java.awt.print.Book;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class Booking {
    private final String bookingId;
    private final Vehicle vehicle;
    private final User user;
    private final String pickUpBranchId;
    private final String dropBranchId;
    private final LocalDateTime startTime;
    private  final LocalDateTime endTime;
    private BookingStatus status= BookingStatus.ACTIVE;

    public Booking( Vehicle vehicle, User user, String pickUpBranchId, String dropBranchId, LocalDateTime startTime, LocalDateTime endTime){
        this.bookingId = UUID.randomUUID().toString();
        this.vehicle=vehicle;
        this.user=user;
        this.pickUpBranchId=pickUpBranchId;
        this.dropBranchId=dropBranchId;
        this.startTime=startTime;
        this.endTime=endTime;
    }
}

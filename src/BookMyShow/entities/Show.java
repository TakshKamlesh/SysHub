package BookMyShow.entities;

import java.time.LocalDateTime;
import java.util.List;

public class Show {

    private String id;
    private Movie movie;
    private Screen screen;
    private LocalDateTime startTime;
    private List<Seat> bookedSeats;
}

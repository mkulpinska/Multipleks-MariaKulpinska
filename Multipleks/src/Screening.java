import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Screening {
    private Movie movie;
    private LocalDateTime dateTime;
    private Map<String, Boolean> seats = new HashMap<>(); // seatNumber → isReserved

    public Screening(Movie movie, LocalDateTime dateTime, List<String> seatNumbers) {
        this.movie = movie;
        this.dateTime = dateTime;
        seatNumbers.forEach(s -> seats.put(s, false));
    }

    public void printInfo() {
        System.out.println(movie.getTitle() + " - " + dateTime
                + " | 3D: " + movie.isIs3D()
                + " | VIP: " + movie.isIsVIP());
    }

    public void reservePlaces(String... seatNumbers) {
        for (String seat : seatNumbers) {
            if (!seats.containsKey(seat)) {
                throw new IllegalArgumentException("Seat " + seat + " does not exist");
            }
            if (seats.get(seat)) {
                throw new IllegalStateException("Seat " + seat + " already reserved");
            }
            seats.put(seat, true);
        }
    }

    public void reservePlaces(Seat... seatObjects) {
        for (Seat seat : seatObjects) {
            reservePlaces(seat.getSeatNumber());
        }
    }

    public Movie getMovie() {
        return movie;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }
}
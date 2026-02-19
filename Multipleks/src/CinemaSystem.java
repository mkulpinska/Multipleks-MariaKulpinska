import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CinemaSystem {
    private List<Cinema> cinemas = new ArrayList<>();
    private List<Ticket> tickets = new ArrayList<>();

    public void addCinema(Cinema cinema) {
        cinemas.add(cinema);
    }

    // Repertuar na najbliższy tydzień dla wszystkich kin
    public void printProgrammeForNextWeek() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime weekLater = now.plusDays(7);

        for (Cinema cinema : cinemas) {
            System.out.println("Repertuar kina " + cinema.getName() + " na najbliższy tydzień:");
            for (Screening s : cinema.getScreenings()) {
                if (!s.getDateTime().isBefore(now) && !s.getDateTime().isAfter(weekLater)) {
                    s.printInfo();
                }
            }
            System.out.println();
        }
    }

    // Zakup biletu z wyprzedzeniem (bez konta – tylko email)
    public Ticket buyTicket(String customerEmail, Screening screening, String seatNumber) {
        // Rezerwujemy miejsce (jeśli wolne)
        screening.reservePlaces(seatNumber);
        // Tworzymy bilet
        Ticket ticket = new Ticket(screening, seatNumber, customerEmail, true);
        tickets.add(ticket);
        System.out.println("Zakupiono bilet dla: " + customerEmail
                + " | Seans: " + screening.getMovie().getTitle()
                + " | Miejsce: " + seatNumber);
        return ticket;
    }

    // Sprawdzenie swoich biletów po emailu
    public void printTicketsForEmail(String email) {
        tickets.stream()
                .filter(t -> t.getCustomerEmail().equalsIgnoreCase(email))
                .forEach(t -> System.out.println(
                        "Film: " + t.getScreening().getMovie().getTitle()
                                + " | Data: " + t.getScreening().getDateTime()
                                + " | Miejsce: " + t.getSeatNumber()
                                + " | VIP: " + t.getScreening().getMovie().isIsVIP()
                                + " | 3D: " + t.getScreening().getMovie().isIs3D()
                ));
    }
}
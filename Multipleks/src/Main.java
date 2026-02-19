import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        CinemaSystem system = new CinemaSystem();

        Cinema cinema1 = new Cinema("Super Tarasy", "ul. Akademicka 5");
        Cinema cinema2 = new Cinema("Mega Plaza", "ul. Kwiatowa 10");

        system.addCinema(cinema1);
        system.addCinema(cinema2);

        Movie movie1 = new Movie("James Bond", 120, false, true); // VIP
        Movie movie2 = new Movie("Avatar 3D", 150, true, false); // 3D
        Movie movie3 = new Movie("Komedia Rodzinna", 90, false, false);

        cinema1.addMovie(movie1);
        cinema1.addMovie(movie2);
        cinema2.addMovie(movie3);

        List<String> seats = List.of("H34", "H35", "H36", "H37");
        Screening s1 = new Screening(movie1, LocalDateTime.now().plusDays(1), seats);
        Screening s2 = new Screening(movie2, LocalDateTime.now().plusDays(3), seats);
        Screening s3 = new Screening(movie3, LocalDateTime.now().plusDays(5), seats);

        cinema1.addScreening(s1);
        cinema1.addScreening(s2);
        cinema2.addScreening(s3);

        System.out.println("=== REPERTUAR NA NAJBLIŻSZY TYDZIEŃ ===");
        system.printProgrammeForNextWeek();

        System.out.println("\n=== REZERWACJA MIEJSC (bez zakupu) ===");
        s1.reservePlaces("H34", "H35");

        System.out.println("\n=== ZAKUP BILETÓW Z WYPRZEDZENIEM ===");
        Ticket t1 = system.buyTicket("anna@example.com", s1, "H36");
        Ticket t2 = system.buyTicket("anna@example.com", s2, "H37");
        Ticket t3 = system.buyTicket("jan@example.com", s3, "H34");

        System.out.println("\n=== BILETY ANNY ===");
        system.printTicketsForEmail("anna@example.com");

        System.out.println("\n=== BILETY JANA ===");
        system.printTicketsForEmail("jan@example.com");

        System.out.println("\n=== WYSZUKIWANIE FILMU W KINIE 1 ===");
        Movie found = cinema1.findMovie("James Bon");
        if (found != null) {
            System.out.println("Znaleziony film: " + found.getTitle()
                    + " | 3D: " + found.isIs3D()
                    + " | VIP: " + found.isIsVIP());
        }
    }
}
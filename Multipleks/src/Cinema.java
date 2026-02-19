import java.util.ArrayList;
import java.util.List;

public class Cinema {
    private String name;
    private String address;
    private List<Screening> screenings = new ArrayList<>();
    private List<Movie> movies = new ArrayList<>();

    public Cinema(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    public void printProgramme() {
        System.out.println("Repertuar kina " + name + ":");
        screenings.forEach(Screening::printInfo);
    }

    public Screening[] getScreenings() {
        return screenings.toArray(new Screening[0]);
    }

    public List<Screening> getScreeningsList() {
        return screenings;
    }

    public Movie findMovie(String title) {
        return movies.stream()
                .filter(m -> m.getTitle().equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);
    }

    public String getName() {
        return name;
    }
}
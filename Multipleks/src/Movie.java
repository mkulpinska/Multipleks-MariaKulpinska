public class Movie {
    private String title;
    private int durationMinutes;
    private boolean is3D;
    private boolean isVIP;

    public Movie(String title, int durationMinutes, boolean is3D, boolean isVIP) {
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.is3D = is3D;
        this.isVIP = isVIP;
    }

    public String getTitle() {
        return title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isIs3D() {
        return is3D;
    }

    public boolean isIsVIP() {
        return isVIP;
    }
}
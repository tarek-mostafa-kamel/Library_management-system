package library.model;

public class DVD extends LibraryItem {

    private String director;
    private int durationMinutes;

    public DVD(String title, String category, String director, int durationMinutes) {
        super(title, category);
        this.director = director;
        this.durationMinutes = durationMinutes;
    }

    private DVD(DVD source) {
        super(source);
        this.director = source.director;
        this.durationMinutes = source.durationMinutes;
    }

    @Override
    public LibraryItem clone() {
        return new DVD(this);
    }

    @Override
    public String getType() {
        return "DVD";
    }

    public String getDirector() {
        return director;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }
}

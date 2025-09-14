package Packages.ListAthletes;

public class Athletes {

    private String name;
    private String sport;
    private double rating;

    public Athletes(String name, String sport, double rating) {
        this.name = name;
        this.sport = sport;
        this.rating = rating;
    }

    public String getName() {
        return name;
    }

    public String  getSport() {
        return sport;
    }

    public double getRating() {
        return rating;
    }
}

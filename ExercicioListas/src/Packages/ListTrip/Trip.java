package Packages.ListTrip;

public class Trip {

    private String destinatiom;
    private int durationInDays;

    public Trip(String destinatiom, int durationInDays) {
        this.destinatiom = destinatiom;
        this.durationInDays = durationInDays;
    }

    public String getDestinatiom() {
        return destinatiom;
    }

    public int getDurationInDays() {
        return durationInDays;
    }
}

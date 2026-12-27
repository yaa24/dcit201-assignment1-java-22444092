/**
 * Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 2
 */

public class IntercityBus extends Vehicle {
    private boolean airConditioned;

    public IntercityBus(String registrationNum, String route, int maxcapacity, double baseFare, boolean airConditioned) {
        super(registrationNum, route, maxcapacity, baseFare);
        this.airConditioned = airConditioned;
    }

    public boolean isAirConditioned() {
        return airConditioned;
    }

    @Override
    public double calculateFare(double distanceKm) {
        double total = getBaseFare() + (1.20 * distanceKm);
        if (airConditioned) {
            total = total * 1.20;
        }
        return total;
    }

    @Override
    public String getDetails() {
        String acStatus = airConditioned ? "AC" : "Non-AC";
        return super.getDetails() + " | Type: Intercity Bus (" + acStatus + ")";
    }
}

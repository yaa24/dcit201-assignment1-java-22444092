/* Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 2
 */

public class Taxi extends Vehicle {
    private boolean metered;

    public Taxi(String registrationNum, String route, int maxcapacity, double Fare, boolean metered) {
        super(registrationNum, route, maxcapacity, Fare);
        this.metered = metered;
    }

    public boolean isMetered() {
        return metered;
    }

    @Override
    public double calculateFare(double distanceKm) {
        if (metered) {
            return getBaseFare() + (2.50 * distanceKm);
        } else {
            return getBaseFare() * 3.0;
        }
    }

    @Override
    public String getDetails() {
        String meterStatus = metered ? "Yes" : "No";
        return super.getDetails() + " | Type: Taxi | Metered: " + meterStatus;
    }

}

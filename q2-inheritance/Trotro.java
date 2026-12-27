/**
 * Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 2
 */

public class Trotro extends Vehicle {
    private String mateName;

    public Trotro(String regNum, String route, int maxCapacity, double fare, String conductor) {
        super(regNum, route, maxCapacity, fare);
        this.mateName = conductor;
    }

    public String getMateName() {
        return mateName;
    }

    @Override
    public double calculateFare(double distanceKm) {
        return getBaseFare() + (0.50 * distanceKm);
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Type: Trotro | Mate: " + mateName;
    }
}

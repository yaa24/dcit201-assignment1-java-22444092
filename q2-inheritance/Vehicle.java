/**
 * Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 2
 */

public class Vehicle {
    private String registrationNumber;
    private String route;
    private int capacity;
    private double baseFare;

    public Vehicle(String registrationNum, String route, int maxCapacity, double fare) {
        this.registrationNumber = registrationNum;
        this.route = route;
        this.capacity = maxCapacity;
        this.baseFare = fare;
    }

    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getRoute() {
        return route;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getBaseFare() {
        return baseFare;
    }

    public double calculateFare(double distance) {
        return baseFare;
    }

    public String getDetails() {
        return String.format("Reg: %s | Route: %s | Capacity: %d seats | Base Fare: GHS %.2f",
                registrationNumber, route, capacity, baseFare);
    }
}

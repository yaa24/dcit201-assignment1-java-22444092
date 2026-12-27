/**
 * Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 2
 */

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GB-7866-20", "Adenta - Lapaz", 20, 15.0, "Kofi"),
            new Taxi("GT-5430-22", "Dodowa - Airport", 4, 18.0, true),
            new Taxi("GZ-7790-24", "Dansoman - Oyarifa", 4, 20.0, false),
            new IntercityBus("GE-3041-23", "Accra - Cape Coast", 45, 50.0, true),
            new VipBus("GN-9901-24", "Accra - Tamale", 30, 650.0, true, true)
        };

        double distanceKm = 20.0;

        System.out.println("=== Transport Vehicle Fare Breakdown (" + distanceKm + " km trip) ===\n");

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for %.0f km: GHS %.2f%n%n", distanceKm, v.calculateFare(distanceKm));
        }
    }
}

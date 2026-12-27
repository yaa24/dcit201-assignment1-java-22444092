/**
 * Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 2
 */

public class VipBus extends IntercityBus {
    private boolean wifiAvailable;

    public VipBus(String registrationNum, String route, int maxcapacity, double baseFare, boolean ac, boolean wifiAvailability) {
        super(registrationNum, route, maxcapacity, baseFare, ac);
        this.wifiAvailable = wifiAvailability;
    }

    public boolean isWifiAvailable() {
        return wifiAvailable;
    }

    @Override
    public double calculateFare(double distanceKm) {
        return super.calculateFare(distanceKm) + 15.0;
    }

    @Override
    public String getDetails() {
        String wifiStatus = wifiAvailable ? "Available" : "None";
        return super.getDetails() + " | Class: VIP | Wi-Fi: " + wifiStatus;
    }
}

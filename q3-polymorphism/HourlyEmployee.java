/**
 * Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 3
 */

public class HourlyEmployee extends Employee {
    private double hoursWorked;
    private double hourlyRate;

    public HourlyEmployee(String empName, String empId, double hoursWorked, double hourlyRate) {
        super(empName, empId, 0.0);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 40.0) {
            return hoursWorked * hourlyRate;
        } else {
            double regularPay = 40.0 * hourlyRate;
            double overtimePay = (hoursWorked - 40.0) * hourlyRate * 1.5;
            return regularPay + overtimePay;
        }
    }

    @Override
    public String getRole() {
        return "Hourly Employee";
    }
}

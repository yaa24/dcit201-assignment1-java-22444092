/**
 * Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 3
 */

public class CommissionEmployee extends Employee {
    private double totalSales;
    private double rate;

    public CommissionEmployee(String empName, String empId, double empSalary, double totalSales, double rate) {
        super(empName, empId, empSalary);
        this.totalSales = totalSales;
        this.rate = rate;
    }

    public double getTotalSales() {
        return totalSales;
    }

    public double getCommissionRate() {
        return rate;
    }

    @Override
    public double calculatePay() {
        return getBaseSalary() + (totalSales * rate);
    }

    @Override
    public String getRole() {
        return "Commission Employee";
    }
}

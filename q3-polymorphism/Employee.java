/**
 * Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 3
 */

public class Employee {
    private String empName;
    private String empId;
    private double empSalary;

    public Employee(String name, String id, double salary) {
        this.empName = name;
        this.empId = id;
        this.empSalary = salary;
    }

    public String getFullName() {
        return empName;
    }

    public String getEmployeeId() {
        return empId;
    }

    public double getBaseSalary() {
        return empSalary;
    }

    public double calculatePay() {
        return empSalary;
    }

    public String getRole() {
        return "Employee";
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - %s | Pay: GHS %.2f",
                empName, empId, getRole(), calculatePay());
    }
}

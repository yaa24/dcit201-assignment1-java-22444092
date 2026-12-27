/**
 * Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 3
 */

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] team = {
            new Employee("Nana Abena Owusu", "EMP-101", 5200.0),
            new HourlyEmployee("Kwabena Frimpong", "EMP-102", 85.0, 45.0),
            new CommissionEmployee("Christine Mensah", "EMP-103", 23052.0, 18000.0, 0.20),
            new Intern("Asantewaa Amoateng", "INT-201", 1350.0, "University of Ghana")
        };

        System.out.println("=== 1. Staff Payroll Summary ===");
        for (Employee emp : team) {
            System.out.println(emp);
        }

        System.out.println("\n=== 2. Total Monthly Payroll ===");
        System.out.printf("Total Payroll: GHS %.2f%n", Payroll.totalPayroll(team));

        System.out.println("\n=== 3. Overloaded Bonus Calculations ===");
        System.out.printf("10%% bonus for %s: GHS %.2f%n",
                team[1].getFullName(), Payroll.calculateBonus(team[1], 10.0));
        System.out.printf("10%% + GHS 500 fixed bonus for %s: GHS %.2f%n",
                team[2].getFullName(), Payroll.calculateBonus(team[2], 10.0, 500.0));

        System.out.println("\n=== 4. Detailed Employee Descriptions ===");
        for (Employee emp : team) {
            System.out.println(Payroll.describe(emp));
        }
    }
}

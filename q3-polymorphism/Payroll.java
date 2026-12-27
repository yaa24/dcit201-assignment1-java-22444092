/**
 * Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 3
 */

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double tt = 0.0;
        for (Employee e : staff) {
            tt += e.calculatePay();
        }
        return tt;
    }

    public static double calculateBonus(Employee emp, double bonusPercent) {
        return emp.calculatePay() * (bonusPercent / 100.0);
    }

    public static double calculateBonus(Employee e, double bPercent, double bonus) {
        return calculateBonus(e, bPercent) + bonus;
    }

    public static String describe(Employee s) {
        if (s instanceof HourlyEmployee h) {
            return String.format("%s is an Hourly Staff working %.1f hrs at GHS %.2f/hr.",
                    h.getFullName(), h.getHoursWorked(), h.getHourlyRate());
        } else if (s instanceof CommissionEmployee c) {
            return String.format("%s is a Commission Staff with GHS %.2f in sales (%.0f%% rate).",
                    c.getFullName(), c.getTotalSales(), c.getCommissionRate() * 100);
        } else if (s instanceof Intern i) {
            return String.format("%s is an Intern from %s receiving a GHS %.2f stipend.",
                    i.getFullName(), i.getSchool(), i.getBaseSalary());
        } else {
            return String.format("%s is a Salaried Staff with a base pay of GHS %.2f.",
                    s.getFullName(), s.getBaseSalary());
        }
    }
}

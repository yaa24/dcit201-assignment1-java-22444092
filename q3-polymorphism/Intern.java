/**
 * Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 3
 */

public class Intern extends Employee {
    private String school;

    public Intern(String intName, String intId, double stipend, String school) {
        super(intName, intId, stipend);
        this.school = school;
    }

    public String getSchool() {
        return school;
    }

    @Override
    public double calculatePay() {
        return getBaseSalary();
    }

    @Override
    public String getRole() {
        return "Intern (" + school + ")";
    }
}

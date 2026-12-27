// Name: Princess Archer | ID: 22437810 | Q3
public class Employee {
    private final String name;
    private final String staffId;
    private final double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() { return name; }
    public String getStaffId() { return staffId; }
    public String getRole() { return "Salaried"; }
    public double calculatePay() { return monthlySalary; }

    @Override
    public String toString() {
        // Calls getRole() and calculatePay() so subclasses show their own values
        return String.format("%s | %s | %s | GHS %.2f", staffId, name, getRole(), calculatePay());
    }
}
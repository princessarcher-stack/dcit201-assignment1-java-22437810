// Name: Princess Archer | ID: 22437810 | Q3
public class HourlyEmployee extends Employee {
    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() { return hoursWorked; }

    @Override
    public String getRole() { return "Hourly"; }

    @Override
    public double calculatePay() {
        // Overtime (hours above 160) pays 1.5x
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }
        return (160 * hourlyRate) + ((hoursWorked - 160) * hourlyRate * 1.5);
    }
}
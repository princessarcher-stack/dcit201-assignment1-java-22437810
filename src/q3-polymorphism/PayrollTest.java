// Name: Princess Archer | ID: 22437810 | Q3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Dr. Boateng", "S001", 6000),
                new HourlyEmployee("Esi", "S002", 25, 170),
                new CommissionEmployee("Kwame", "S003", 2000, 10000, 0.05),
                new Intern("Akosua", "S004")
        };

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println("  " + Payroll.describe(e));
        }

        System.out.printf("Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% Bonus (S001): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% Bonus (S001): GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));
    }
}
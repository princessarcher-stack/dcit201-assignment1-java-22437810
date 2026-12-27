// Name: Princess Archer | ID: 22437810 | Q3
public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    // Overloaded methods = compile-time polymorphism
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return e.getName() + " worked " + h.getHoursWorked() + " hours.";
        }
        if (e instanceof CommissionEmployee c) {
            return e.getName() + " sold GHS " + c.getSalesTotal() + ".";
        }
        return e.getName() + " is on a fixed amount.";
    }
}

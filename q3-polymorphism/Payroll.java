
public class Payroll {

    // Calculate total payroll
    public static double totalPayroll(Employee[] staff) {

        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Bonus of 10%
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    // Bonus using a specified percentage
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    // Describe employee using pattern matching
    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee h) {
            return e.getName() + " worked "
                    + h.getHoursWorked() + " hours.";

        } else if (e.getClass().getSimpleName().toLowerCase().contains("commission")) {
            try {
                double sales = (double) e.getClass().getMethod("getSalesTotal").invoke(e);
                return e.getName() + " made sales of GHS "
                        + String.format("%.2f", sales);
            } catch (ReflectiveOperationException ex) {
                return e.getName() + " made commission sales.";
            }

        } else if (e.getClass().getSimpleName().toLowerCase().contains("intern")) {
            return e.getName() + " is on a fixed amount.";

        } else {
            return e.getName() + " receives a monthly salary.";
        }
    }
}
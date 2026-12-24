public class PayrollTest {

    private static class Employee {
        private final String name;
        private final String employeeId;
        private final double baseSalary;

        public Employee(String name, String employeeId, double baseSalary) {
            this.name = name;
            this.employeeId = employeeId;
            this.baseSalary = baseSalary;
        }

        public String getName() {
            return name;
        }

        public String getEmployeeId() {
            return employeeId;
        }

        public double calculateSalary() {
            return baseSalary;
        }

        @Override
        public String toString() {
            return String.format("Employee [Name: %s, ID: %s, Salary: GHS %.2f]",
                    name, employeeId, calculateSalary());
        }
    }

    private static class HourlyEmployee extends Employee {
        private final double hourlyRate;
        private final int hoursWorked;

        public HourlyEmployee(String name, String employeeId,
                              double hourlyRate, int hoursWorked) {
            super(name, employeeId, 0);
            this.hourlyRate = hourlyRate;
            this.hoursWorked = hoursWorked;
        }

        @Override
        public double calculateSalary() {
            return hourlyRate * hoursWorked;
        }

        @Override
        public String toString() {
            return String.format("Hourly Employee [Name: %s, ID: %s, Pay: GHS %.2f]",
                    getName(), getEmployeeId(), calculateSalary());
        }
    }

    private static class CommissionEmployee extends Employee {
        private final double baseSalary;
        private final double sales;
        private final double commissionRate;

        public CommissionEmployee(String name, String employeeId,
                                  double baseSalary, double sales,
                                  double commissionRate) {
            super(name, employeeId, baseSalary);
            this.baseSalary = baseSalary;
            this.sales = sales;
            this.commissionRate = commissionRate;
        }

        @Override
        public double calculateSalary() {
            return baseSalary + sales * commissionRate;
        }

        @Override
        public String toString() {
            return String.format("Commission Employee [Name: %s, ID: %s, Pay: GHS %.2f]",
                    getName(), getEmployeeId(), calculateSalary());
        }
    }

    private static class Intern extends Employee {
        private static final double STIPEND = 500.0;
        private final String employeeId;

        public Intern(String name, String employeeId) {
            super(name, employeeId, STIPEND);
            this.employeeId = employeeId;
        }

        public double calculateSalary() {
            return STIPEND;
        }

        @Override
        public String toString() {
            return String.format("Intern [Name: %s, ID: %s, Stipend: GHS %.2f]",
                    getName(), employeeId, calculateSalary());
        }
    }

    private static class Payroll {
        private static double salaryOf(Employee employee) {
            try {
                java.lang.reflect.Method calculateSalary =
                        employee.getClass().getMethod("calculateSalary");
                return ((Number) calculateSalary.invoke(employee)).doubleValue();
            } catch (ReflectiveOperationException ignored) {
                // Continue with a base-salary getter if Employee is used directly.
            }

            for (String getterName : new String[]{"getSalary", "getBaseSalary"}) {
                try {
                    java.lang.reflect.Method getter =
                            employee.getClass().getMethod(getterName);
                    return ((Number) getter.invoke(employee)).doubleValue();
                } catch (ReflectiveOperationException ignored) {
                    // Try the next supported getter name.
                }
            }

            throw new IllegalArgumentException("Employee salary could not be determined for "
                    + employee.getClass().getName());
        }

        public static double totalPayroll(Employee[] employees) {
            double total = 0.0;
            for (Employee employee : employees) {
                total += salaryOf(employee);
            }
            return total;
        }

        public static double calculateBonus(Employee employee) {
            return calculateBonus(employee, 10);
        }

        public static double calculateBonus(Employee employee, double percent) {
            return salaryOf(employee) * percent / 100.0;
        }

        public static String describe(Employee employee) {
            return employee.toString();
        }
    }

    public static void main(String[] args) {

        Employee[] staff = {

            new Employee("Ama Mensah", "ST001", 5000),

            new HourlyEmployee("Kojo Asante", "ST002",
                    25, 180),

            new CommissionEmployee("Akua Boateng", "ST003",
                    2000, 10000, 0.05),

            new Intern("Yaw Mensah", "ST004")
        };

        // Print employee details
        System.out.println("===== STAFF PAYROLL =====");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        // Total payroll
        System.out.printf("%nTotal Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        // Bonus calculations
        System.out.printf("%n10%% Bonus for %s: GHS %.2f%n",
                staff[0].getName(),
                Payroll.calculateBonus(staff[0]));

        System.out.printf("15%% Bonus for %s: GHS %.2f%n",
                staff[0].getName(),
                Payroll.calculateBonus(staff[0], 15));

        // Describe every employee
        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}

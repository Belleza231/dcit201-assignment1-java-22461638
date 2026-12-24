public class Intern extends Employee {

    public Intern(String name, String staffId) {
        super(name, staffId, 1200.00);
    }

    @Override
    public double calculatePay() {
        return 1200.00;
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}

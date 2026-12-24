public class MoMoWallet {

    // Private fields
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    // Daily withdrawal limit
    public static final double DAILY_LIMIT = 5000.0;

    // Constructor
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    // Deposit method
    public boolean deposit(double amount) {

        if (amount <= 0) {
            return false;
        }

        balance += amount;
        transactionCount++;

        return true;
    }

    // Withdrawal method
    public boolean withdraw(double amount, String pin) {

        if (!this.pin.equals(pin)) {
            return false;
        }

        if (amount <= 0 || amount > balance) {
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        return true;
    }

    // Transfer method
    public boolean transfer(MoMoWallet to, double amount, String pin) {

        if (to == null || to == this) {
            return false;
        }

        if (amount <= 0) {
            return false;
        }

        if (withdraw(amount, pin)) {
            to.deposit(amount);
            return true;
        }

        return false;
    }

    // Change PIN method
    public boolean changePin(String oldPin, String newPin) {

        if (!this.pin.equals(oldPin)) {
            return false;
        }

        if (newPin == null || !newPin.matches("\\d{4}")) {
            return false;
        }

        this.pin = newPin;

        return true;
    }

    // Getter methods
    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    // Masked phone number
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3)
                + "****"
                + phoneNumber.substring(7);
    }

    // toString method
    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f",
                ownerName, getMaskedPhone(), balance);
    }
}


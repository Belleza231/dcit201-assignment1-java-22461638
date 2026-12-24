public class WalletTest {

        private static class MoMoWallet {
                private final String owner;
                private final String phoneNumber;
                private String pin;
                private double balance;
                private double withdrawnToday;
                private static final double DAILY_LIMIT = 3000;

                MoMoWallet(String owner, String phoneNumber, String pin) {
                        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
                                throw new IllegalArgumentException("Phone number must be 10 digits and start with 0");
                        }
                        this.owner = owner;
                        this.phoneNumber = phoneNumber;
                        this.pin = pin;
                }

                boolean deposit(double amount) {
                        if (amount <= 0) return false;
                        balance += amount;
                        return true;
                }

                boolean withdraw(double amount, String enteredPin) {
                        if (amount <= 0 || !pin.equals(enteredPin) || amount > balance
                                        || withdrawnToday + amount > DAILY_LIMIT) return false;
                        balance -= amount;
                        withdrawnToday += amount;
                        return true;
                }

                boolean transfer(MoMoWallet recipient, double amount, String enteredPin) {
                        if (recipient == null || recipient == this || !withdraw(amount, enteredPin)) return false;
                        recipient.balance += amount;
                        return true;
                }

                boolean changePin(String oldPin, String newPin) {
                        if (!pin.equals(oldPin) || newPin == null || newPin.isEmpty()) return false;
                        pin = newPin;
                        return true;
                }

                @Override
                public String toString() {
                        return "MoMoWallet{owner='" + owner + "', phoneNumber='" + phoneNumber
                                        + "', balance=" + balance + "}";
                }
        }

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 = new MoMoWallet(
                "Kojo Asante", "0207654321", "5678");

        // Valid deposit
        System.out.println("Valid deposit: "
                + wallet1.deposit(3000));

        // Invalid deposit
        System.out.println("Invalid deposit: "
                + wallet1.deposit(0));

        // Withdrawal with wrong PIN
        System.out.println("Wrong PIN withdrawal: "
                + wallet1.withdraw(500, "1111"));

        // Successful withdrawal
        System.out.println("Successful withdrawal: "
                + wallet1.withdraw(1000, "1234"));

        // Transfer between wallets
        System.out.println("Successful transfer: "
                + wallet1.transfer(wallet2, 500, "1234"));

        // Withdrawal larger than balance
        System.out.println("Withdrawal above balance: "
                + wallet1.withdraw(2000, "1234"));

        // Deposit more money to test daily limit
        wallet1.deposit(5000);

        // Withdrawal that exceeds daily limit
        System.out.println("Withdrawal above daily limit: "
                + wallet1.withdraw(4000, "1234"));

        // Change PIN
        System.out.println("PIN changed: "
                + wallet1.changePin("1234", "4321"));

        // Catch invalid phone number
        try {
            new MoMoWallet("Kofi Mensah", "123456", "1234");

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: "
                    + e.getMessage());
        }

        // Display both wallets
        System.out.println("\n--- FINAL WALLET DETAILS ---");

        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}


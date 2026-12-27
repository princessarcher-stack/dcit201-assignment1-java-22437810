// Name: Princess Archer | ID: 22437810 | Q1
public class MoMoWallet {
    // Max amount that can be withdrawn in one day
    public static final double DAILY_LIMIT = 5000.0;

    // Private fields so outside code cannot read/change them directly
    private String ownerName;
    private final String phoneNumber; // Cannot change after creation
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    // Validates phone and PIN before creating the wallet
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Phone must be 10 digits starting with 0.");
        }
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    // Adds money if amount is positive
    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    // Removes money if PIN matches, amount is valid, balance is enough, and daily limit isn't exceeded
    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin) || amount <= 0 || amount > balance) {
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

    // Sends money to another wallet by withdrawing here and crediting there
    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        if (!withdraw(amount, pin)) {
            return false;
        }
        to.balance += amount;
        to.transactionCount++;
        return true;
    }

    // Updates PIN only if old PIN is right and new PIN is 4 digits
    public boolean changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin) || newPin == null || !newPin.matches("\\d{4}")) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

    // Read-only getters (intentionally no setBalance() or getPin())
    public String getOwnerName() { return ownerName; }
    public String getPhoneNumber() { return phoneNumber; }
    public double getBalance() { return balance; }
    public int getTransactionCount() { return transactionCount; }

    // Hides middle digits for display (e.g., 024****567)
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    // Readable summary of the wallet
    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}


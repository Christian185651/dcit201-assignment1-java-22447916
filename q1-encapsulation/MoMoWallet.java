//momo wallet     GBLI CHRISTIAN TETTEH  22447916
public class MoMoWallet {
    public static void main(String[] args) {
        
    }
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("^0\\d{9}$")) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0.");
        }
        if (pin == null || !pin.matches("^\\d{4}$")) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        this.balance += amount;
        this.transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (pin == null || !this.pin.equals(pin)) {
            return false;
        }
        if (amount <= 0 || amount > this.balance) {
            return false;
        }
        if (this.withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        this.balance -= amount;
        this.withdrawnToday += amount;
        this.transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this || this.phoneNumber.equals(to.phoneNumber)) {
            return false;
        }
        // Uses own withdraw() (which checks PIN, balance, and daily limit, and increments transactionCount)
        if (this.withdraw(amount, pin)) {
            to.deposit(amount);
            return true;
        }
        return false;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (oldPin == null || !this.pin.equals(oldPin)) {
            return false;
        }
        if (newPin == null || !newPin.matches("^\\d{4}$")) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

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

    public String getMaskedPhone() {
        // Formats 10-digit number like 0241234567 into 024****567
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}

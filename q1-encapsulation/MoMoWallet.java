

/**
 * Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 1
 */

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNum;
    private String pin;
    private double balance;
    private double dailyWithdrawal;
    private int transCount;

    public MoMoWallet(String accountHolder, String phone, String pin) {
        if (pin == null || pin.length() != 4 || !onlyDigits(pin)) {
            throw new IllegalArgumentException("Invalid PIN!! PIN must be 4 digits.");
        }
        if (phone == null || phone.length() != 10 || !phone.startsWith("0") || !onlyDigits(phone)) {
            throw new IllegalArgumentException("Invalid phone number!! Phone number must be 10 digits and start with 0.");
        }

        this.ownerName = accountHolder;
        this.phoneNum = phone;
        this.pin = pin;
        this.balance = 0.0;
        this.dailyWithdrawal = 0.0;
        this.transCount = 0;
    }

    private boolean onlyDigits(String value) {
        for (int i = 0; i < value.length(); i++) {
            if (!Character.isDigit(value.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public boolean deposit(double amt) {
        if (amt <= 0) {
            return false;
        }
        balance += amt;
        transCount++;
        return true;
    }

    public boolean withdraw(double depAmount, String pin) {
        if (!this.pin.equals(pin)) {
            return false;
        }
        if (depAmount <= 0 || depAmount > balance) {
            return false;
        }
        if (dailyWithdrawal + depAmount > DAILY_LIMIT) {
            return false;
        }

        balance -= depAmount;
        dailyWithdrawal += depAmount;
        transCount++;
        return true;
    }

    public boolean transfer(MoMoWallet recipient, double amount, String inputPin) {
        if (recipient == null || recipient == this) {
            return false;
        }
        if (this.withdraw(amount, inputPin)) {
            recipient.deposit(amount);
            return true;
        }
        return false;
    }

    public boolean changePin(String initialPin, String updatedPin) {
        if (!this.pin.equals(initialPin)) {
            return false;
        }
        if (updatedPin == null || updatedPin.length() != 4 || !onlyDigits(updatedPin)) {
            return false;
        }
        this.pin = updatedPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNum;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transCount;
    }

    public String getMaskedPhone() {
        return phoneNum.substring(0, 3) + "****" + phoneNum.substring(7, 10);
    }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}

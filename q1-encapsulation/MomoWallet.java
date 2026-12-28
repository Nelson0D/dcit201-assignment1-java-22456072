//name: Nelson Owusu Duodu   Student ID: 22456072   Question 1
class MomoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

    public MomoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || phoneNumber.length() != 10) {
            throw new IllegalArgumentException("Phone number must and have 10 digits");
        }
        for (int i = 0; i < phoneNumber.length(); i++) {
            if (phoneNumber.charAt(0) != '0' || !Character.isDigit(phoneNumber.charAt(i))) {
                throw new IllegalArgumentException("Phone number must start with 0 and have 10 digits.");
            }
        }
        if (pin == null || pin.length() != 4) {
            throw new IllegalArgumentException("PIN must be 4 digits.");
        }
        for (int i = 0; i < pin.length(); i++) {
            if (!Character.isDigit(pin.charAt(i))) {
                throw new IllegalArgumentException("PIN must be 4 digits.");
            }
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
    }

    boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin) || amount <= 0 || amount > balance || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    boolean transfer(MomoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        if (!withdraw(amount, pin)) {
            return false;
        }
        to.deposit(amount);
        transactionCount++;
        return true;
    }

    boolean changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin) || newPin == null || newPin.length() != 4) {
            return false;
        }
        for (int i = 0; i < newPin.length(); i++) {
            if (!Character.isDigit(newPin.charAt(i))) {
                return false;
            }
        }
        this.pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone(){
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
        }

    @Override
    public String toString() {
        return ownerName + " " + "(" + getMaskedPhone() + "):" + "GHS" + String.format("%.2f",balance);
    }
}


public class Account {
    private long accountNumber;
    private String name;
    private int balance;
    private int transactionPin;

    public Account(long accountNumber, String name, int defaultPin) {
        validatePinFormat(defaultPin);
        this.accountNumber = accountNumber;
        this.name = name;
        this.transactionPin = defaultPin;
        this.balance = 0;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    private void validatePinFormat(int pin) {
        if (pin < 1000 || pin > 9999) {
            throw new InvalidPinException("PIN must be 4 digits");
        }
    }

    public void verifyPin(int pin) {
        validatePinFormat(pin);
        if (this.transactionPin != pin) {
            throw new InvalidPinException("Invalid PIN");
        }
    }

    public void deposit(int amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero");
        }
        balance = balance + amount;
    }

    public void deposit(int amount, int pin) {
        verifyPin(pin);
        deposit(amount);
    }

    private void withdraw(int amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds");
        }
        balance = balance - amount;
    }

    public void withdraw(int amount, int pin) {
        verifyPin(pin);
        withdraw(amount);
    }

    public void changeTransactionPin(int oldPin, int newPin) {
        verifyPin(oldPin);
        validatePinFormat(newPin);
        this.transactionPin = newPin;
    }

    public int getBalance(int pin) {
        verifyPin(pin);
        return balance;
    }
}

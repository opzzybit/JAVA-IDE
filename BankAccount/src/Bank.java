import java.util.ArrayList;

public class Bank {
    private ArrayList<Account> accounts;
    private long nextAccountNumber = 2000000001L;
    private Account loggedInAccount;

    public Bank() {
        accounts = new ArrayList<>();
    }

    public int getNumberOfAccounts() {
        return accounts.size();
    }

    public long register(String name, int defaultPin) {
        long accountNumber = nextAccountNumber;
        accounts.add(new Account(accountNumber, name, defaultPin));
        nextAccountNumber++;
        return accountNumber;
    }

    private Account findAccount(long accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        throw new IllegalArgumentException("Account number not found");
    }

    public void login(long accountNumber, int pin) {
        Account targetAccount = findAccount(accountNumber);
        targetAccount.verifyPin(pin);
        loggedInAccount = targetAccount;
    }

    public void logout() {
        loggedInAccount = null;
    }

    private void verifyLoggedIn() {
        if (loggedInAccount == null) {
            throw new IllegalStateException("Please log in first");
        }
    }

    public String getLoggedInAccountName() {
        verifyLoggedIn();
        return loggedInAccount.getName();
    }

    public void deposit(int amount, int pin) {
        verifyLoggedIn();
        loggedInAccount.deposit(amount, pin);
    }

    public void withdraw(int amount, int pin) {
        verifyLoggedIn();
        loggedInAccount.withdraw(amount, pin);
    }

    public int checkBalance(int pin) {
        verifyLoggedIn();
        return loggedInAccount.getBalance(pin);
    }

    public void transfer(long receiver, int amount, int pin) {
        verifyLoggedIn();
        Account receiverAccount = findAccount(receiver);

        if (receiverAccount == loggedInAccount) {
            throw new IllegalArgumentException("Cannot transfer to your own account");
        }

        int balanceBefore = loggedInAccount.getBalance(pin);

        if (amount > 0 && amount <= balanceBefore) {
            loggedInAccount.withdraw(amount, pin);
            receiverAccount.deposit(amount);
        }
    }

    public void changePin(int oldPin, int newPin) {
        verifyLoggedIn();
        loggedInAccount.changeTransactionPin(oldPin, newPin);
    }
}

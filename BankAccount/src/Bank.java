import java.util.ArrayList;
public class Bank {

        private ArrayList<Account> accounts;
        private ArrayList<Long> accountNumbers;
        private long nextAccountNumber = 2000000001L;
        private Account loggedInAccount;

        public Bank() {
            accounts = new ArrayList<>();
            accountNumbers = new ArrayList<>();
        }

        public int getNumberOfAccounts() {
            return accounts.size();
        }

        private void validatePin(int pin) {
            if (pin < 1000 || pin > 9999) {
                throw new IllegalArgumentException("PIN must be 4 digits");
            }
        }

        public long register(String name, int defaultPin) {
            validatePin(defaultPin);

            long accountNumber = nextAccountNumber++;

            Account account = new Account();
            account.changeTransactionPin(defaultPin);

            accounts.add(account);
            accountNumbers.add(accountNumber);

            return accountNumber;
        }

        private Account findAccount(long accountNumber) {
            for (int i = 0; i < accountNumbers.size(); i++) {
                if (accountNumbers.get(i) == accountNumber) {
                    return accounts.get(i);
                }
            }
            throw new IllegalArgumentException("Account number not found");
        }

        public void login(long accountNumber, int pin) {
            validatePin(pin);
            Account account = findAccount(accountNumber);

            if (account.getTransactionPin() != pin) {
                throw new SecurityException("Invalid PIN");
            }

            loggedInAccount = account;
        }

        public void logout() {
            loggedInAccount = null;
        }

        private void verifyLoggedIn() {
            if (loggedInAccount == null) {
                throw new IllegalStateException("Please log in first");
            }
        }

    public void deposit(int amount, int pin) {
        verifyLoggedIn();
        validatePin(pin);

        if (loggedInAccount.getTransactionPin() != pin) {
            throw new SecurityException("Invalid PIN");
        }

        if (amount > 0) {
            loggedInAccount.deposit(amount);
        }
    }

        public void withdraw(int amount, int pin) {
            verifyLoggedIn();
            validatePin(pin);

            if (loggedInAccount.getTransactionPin() != pin) {
                throw new SecurityException("Invalid PIN");
            }

            if (amount > 0 && amount <= loggedInAccount.getBalance()) {
                loggedInAccount.withdraw(amount);
            }
        }

        public int checkBalance(int pin) {
            verifyLoggedIn();
            validatePin(pin);

            if (loggedInAccount.getTransactionPin() != pin) {
                throw new SecurityException("Invalid PIN");
            }

            return loggedInAccount.getBalance();
        }

        public void transfer(long receiver, int amount, int pin) {
            verifyLoggedIn();
            validatePin(pin);

            Account receiverAccount = findAccount(receiver);

            if (receiverAccount == loggedInAccount) {
                throw new IllegalArgumentException("Cannot transfer to your own account");
            }

            if (loggedInAccount.getTransactionPin() != pin) {
                throw new SecurityException("Invalid PIN");
            }

            if (amount > 0 && amount <= loggedInAccount.getBalance()) {
                loggedInAccount.withdraw(amount);
                receiverAccount.deposit(amount);
            }
        }

        public void changePin(int oldPin, int newPin) {
            verifyLoggedIn();
            validatePin(oldPin);
            validatePin(newPin);

            if (loggedInAccount.getTransactionPin() != oldPin) {
                throw new SecurityException("Invalid PIN");
            }

            loggedInAccount.changeTransactionPin(newPin);
        }
}




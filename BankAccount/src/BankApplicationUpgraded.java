import javax.swing.JOptionPane;

public class BankApplicationUpgraded {
        private static Bank bank = new Bank();

        public static void main(String[] args) {
            println("\t\tWELCOME TO OPZZY BANK");

            while (true) {
                String menu = """
                               BANK MENU
                ===========================================
                1. Create Account.
                2. Login.
                3. Deposit.
                4. Withdraw.
                5. Check Balance.
                6. Transfer.
                7. Change PIN.
                8. Logout.
                0. Exit
                =============================================
                Enter your choice:
                """;

                String choice = input(menu);

                if (choice == null || choice.equals("0")) {
                    println("Thank you for banking with Opzzy Bank!");
                    break;
                }

                switch (choice) {
                    case "1" -> {
                        createAccount();
                    }
                    case "2" -> {
                        login();
                    }
                    case "3" -> {
                        deposit();
                    }
                    case "4" -> {
                        withdraw();
                    }
                    case "5" -> {
                        checkBalance();
                    }
                    case "6" -> {
                        transfer();
                    }
                    case "7" -> {
                        changePin();
                    }
                    case "8" -> {
                        logout();
                    }
                    default -> {
                        printError("Invalid choice, please enter from 0-8");
                    }
                }
            }
        }

        public static void print(Object printOUt) {
            JOptionPane.showMessageDialog(null, printOUt);
        }

        public static void println(Object printOUt) {
            JOptionPane.showMessageDialog(null, printOUt);
        }

        public static void printError(Object printOUt) {
            JOptionPane.showMessageDialog(null, printOUt, "Error", JOptionPane.ERROR_MESSAGE);
        }

        public static String input(String prompt) {
            return JOptionPane.showInputDialog(null, prompt);
        }

        public static void createAccount() {
            try {
                String userName = input("CREATE ACCOUNT\n\nEnter your name:");
                if (userName == null) return;

                int pin = 0;
                while (true) {
                    String pinInput = input("Enter your 4-digit PIN:");
                    if (pinInput == null) return;
                    try {
                        int parsedPin = Integer.parseInt(pinInput);
                        pin = parsedPin;
                        break;
                    }
                    catch (NumberFormatException error) {
                        printError("Error! Please enter digits only, not letters or symbols!");
                    }
                }

                while (true) {
                    String confirmPinInput = input("Confirm your 4-digit PIN:");
                    if (confirmPinInput == null) return;
                    try {
                        int confirmPin = Integer.parseInt(confirmPinInput);
                        if (confirmPin == pin) {
                            break;
                        } else {
                            printError("Wrong PIN!");
                        }
                    }
                    catch (NumberFormatException error) {
                        printError("Error! Please enter digits only, not letters or symbols!");
                    }
                }

                long accountNumber = bank.register(userName, pin);
                println("Account Created!\nYour Account Number is: " + accountNumber);
            }
            catch (IllegalArgumentException error) {
                printError(error.getMessage());
            }
        }

        public static void login() {
            try {
                long accountNumber = 0;
                while (true) {
                    String accountInput = input("LOGIN\n\nEnter your Account Number:");
                    if (accountInput == null) return;
                    try {
                        long parsedAccount = Long.parseLong(accountInput);
                        accountNumber = parsedAccount;
                        break;
                    }
                    catch (NumberFormatException error) {
                        printError("Error! Please enter digits only, not letters or symbols!");
                    }
                }

                int pin = 0;
                while (true) {
                    String pinInput = input("Enter your 4-digit PIN:");
                    if (pinInput == null) return;
                    try {
                        int parsedPin = Integer.parseInt(pinInput);
                        pin = parsedPin;
                        break;
                    }
                    catch (NumberFormatException error) {
                        printError("Error! Please enter digits only, not letters or symbols!");
                    }
                }

                bank.login(accountNumber, pin);
                println("Login Successful!");
            }
            catch (IllegalArgumentException | SecurityException error) {
                printError(error.getMessage());
            }
        }

        public static void deposit() {
            try {
                int amount = 0;
                while (true) {
                    String amountInput = input("DEPOSIT\n\nEnter amount to deposit:");
                    if (amountInput == null) return;
                    try {
                        int parsedAmount = Integer.parseInt(amountInput);
                        amount = parsedAmount;
                        break;
                    }
                    catch (NumberFormatException error) {
                        printError("Error! Please enter digits only, not letters or symbols!");
                    }
                }

                int pin = 0;
                while (true) {
                    String pinInput = input("Enter your 4-digit PIN:");
                    if (pinInput == null) return;
                    try {
                        int parsedPin = Integer.parseInt(pinInput);
                        pin = parsedPin;
                        break;
                    }
                    catch (NumberFormatException error) {
                        printError("Error! Please enter digits only, not letters or symbols!");
                    }
                }

                if (amount <= 0) {
                    printError("Invalid amount! Enter an amount greater than 0.");
                    return;
                }

                bank.deposit(amount, pin);
                println("Deposit Successful!");
            }
            catch (IllegalStateException | IllegalArgumentException | SecurityException error) {
                printError(error.getMessage());
            }
        }

        public static void withdraw() {
            try {
                int amount = 0;
                while (true) {
                    String amountInput = input("WITHDRAW\n\nEnter amount to withdraw:");
                    if (amountInput == null) return;
                    try {
                        int parsedAmount = Integer.parseInt(amountInput);
                        amount = parsedAmount;
                        break;
                    }
                    catch (NumberFormatException error) {
                        printError("Error! Please enter digits only, not letters or symbols!");
                    }
                }

                int pin = 0;
                while (true) {
                    String pinInput = input("Enter your 4-digit PIN:");
                    if (pinInput == null) return;
                    try {
                        int parsedPin = Integer.parseInt(pinInput);
                        pin = parsedPin;
                        break;
                    }
                    catch (NumberFormatException error) {
                        printError("Error! Please enter digits only, not letters or symbols!");
                    }
                }

                int balanceBefore = bank.checkBalance(pin);

                if (amount <= 0) {
                    printError("Invalid amount! Enter an amount greater than 0.");
                    return;
                }

                if (amount > balanceBefore) {
                    printError("Insufficient funds!");
                    return;
                }

                bank.withdraw(amount, pin);
                println("Withdrawal Successful!");
            }
            catch (IllegalStateException | IllegalArgumentException | SecurityException error) {
                printError(error.getMessage());
            }
        }

        public static void checkBalance() {
            try {
                int pin = 0;
                while (true) {
                    String pinInput = input("CHECK BALANCE\n\nEnter your 4-digit PIN:");
                    if (pinInput == null) return;
                    try {
                        int parsedPin = Integer.parseInt(pinInput);
                        pin = parsedPin;
                        break;
                    }
                    catch (NumberFormatException error) {
                        printError("Error! Please enter digits only, not letters or symbols!");
                    }
                }

                int balance = bank.checkBalance(pin);
                println("Your Current Balance is: " + balance);
            }
            catch (IllegalStateException | IllegalArgumentException | SecurityException error) {
                printError(error.getMessage());
            }
        }

        public static void transfer() {
            try {
                long receiverAccount = 0;
                while (true) {
                    String receiverInput = input("TRANSFER\n\nEnter Receiver Account Number:");
                    if (receiverInput == null) return;
                    try {
                        long parsedReceiver = Long.parseLong(receiverInput);
                        receiverAccount = parsedReceiver;
                        break;
                    }
                    catch (NumberFormatException error) {
                        printError("Error! Please enter digits only, not letters or symbols!");
                    }
                }

                int amount = 0;
                while (true) {
                    String amountInput = input("Enter amount to transfer:");
                    if (amountInput == null) return;
                    try {
                        int parsedAmount = Integer.parseInt(amountInput);
                        amount = parsedAmount;
                        break;
                    }
                    catch (NumberFormatException error) {
                        printError("Error! Please enter digits only, not letters or symbols!");
                    }
                }

                int pin = 0;
                while (true) {
                    String pinInput = input("Enter your 4-digit PIN:");
                    if (pinInput == null) return;
                    try {
                        int parsedPin = Integer.parseInt(pinInput);
                        pin = parsedPin;
                        break;
                    }
                    catch (NumberFormatException error) {
                        printError("Error! Please enter digits only, not letters or symbols!");
                    }
                }

                int balanceBefore = bank.checkBalance(pin);

                if (amount <= 0) {
                    printError("Invalid amount! Enter an amount greater than 0.");
                    return;
                }

                if (amount > balanceBefore) {
                    printError("Insufficient funds!");
                    return;
                }

                bank.transfer(receiverAccount, amount, pin);
                println("Transfer Successful!");
            }
            catch (IllegalStateException | IllegalArgumentException | SecurityException error) {
                printError(error.getMessage());
            }
        }

        public static void changePin() {
            try {
                int oldPin = 0;
                while (true) {
                    String oldPinInput = input("CHANGE PIN\n\nEnter your Old 4-digit PIN:");
                    if (oldPinInput == null) return;
                    try {
                        int parsedOldPin = Integer.parseInt(oldPinInput);
                        oldPin = parsedOldPin;
                        break;
                    }
                    catch (NumberFormatException error) {
                        printError("Error! Please enter digits only, not letters or symbols!");
                    }
                }

                int newPin = 0;
                while (true) {
                    String newPinInput = input("Enter your New 4-digit PIN:");
                    if (newPinInput == null) return;
                    try {
                        int parsedNewPin = Integer.parseInt(newPinInput);
                        newPin = parsedNewPin;
                        break;
                    }
                    catch (NumberFormatException error) {
                        printError("Error! Please enter digits only, not letters or symbols!");
                    }
                }

                while (true) {
                    String confirmPinInput = input("Confirm your New 4-digit PIN:");
                    if (confirmPinInput == null) return;
                    try {
                        int confirmPin = Integer.parseInt(confirmPinInput);
                        if (confirmPin == newPin) {
                            break;
                        } else {
                            printError("Wrong PIN!");
                        }
                    }
                    catch (NumberFormatException error) {
                        printError("Error! Please enter digits only, not letters or symbols!");
                    }
                }

                bank.changePin(oldPin, newPin);
                println("PIN Changed Successfully!");
            }
            catch (IllegalStateException | IllegalArgumentException | SecurityException error) {
                printError(error.getMessage());
            }
        }

        public static void logout() {
            bank.logout();
            println("Logged Out Successfully!");
        }
}



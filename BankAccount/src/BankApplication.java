import java.util.Scanner;

public class BankApplication {
    private static Bank bank = new Bank();
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        print();
        print("\t\tWELCOME TO OPZZY BANK");
        print();
        while (true) {
            print();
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
                """;
            print(menu);

            print();
            println("Enter your choice:");
            String choice = input.nextLine();
            print();
            if (choice.equals("0")) {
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
                    print("Invalid choice, please enter from 0-8");
                }
            }
        }
    }

    public static void print(Object printOUt) {
        System.out.print(printOUt);
    }

    public static void print() {
        System.out.println();
    }

    public static void println(Object printOUt) {
        System.out.println(printOUt);
    }

    public static void printError(Object printOUt) {
        System.err.println(printOUt);
    }

    public static void createAccount() {
        print("\t\tCREATE ACCOUNT");
        try {
            print();
            println("Enter your name:");
            String userName = input.nextLine();

            int pin = 0;
            while (true) {
                print();
                println("Enter your 4-digit PIN:");
                String pinInput = input.nextLine();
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
                print();
                println("Confirm your 4-digit PIN:");
                String confirmPinInput = input.nextLine();
                try {
                    int confirmPin = Integer.parseInt(confirmPinInput);
                    if (confirmPin == pin) {
                        break;
                    } else {
                        printError("Wrong PIN!");
                        print();
                    }
                }
                catch (NumberFormatException error) {
                    printError("Error! Please enter digits only, not letters or symbols!");
                }
            }

            long accountNumber = bank.register(userName, pin);
            print();
            println("Account Created!");
            println("Your Account Number is: " + accountNumber);
        }
        catch (IllegalArgumentException error) {
            print();
            printError(error.getMessage());
        }
    }

    public static void login() {
        print("\t\tLOGIN");
        print();
        try {
            long accountNumber = 0;
            while (true) {
                println("Enter your Account Number:");
                String accountInput = input.nextLine();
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
                print();
                println("Enter your 4-digit PIN:");
                String pinInput = input.nextLine();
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
            print();
            println("Login Successful! Welcome, " + bank.getLoggedInAccountName() + "!");
        }
        catch (IllegalArgumentException | SecurityException error) {
            print();
            printError(error.getMessage());
        }
    }

    public static void deposit() {
        print("\t\tDEPOSIT");
        print();
        try {
            int amount = 0;
            while (true) {
                println("Enter amount to deposit:");
                String amountInput = input.nextLine();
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
                print();
                println("Enter your 4-digit PIN:");
                String pinInput = input.nextLine();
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
            print();
            println("Deposit Successful!");
        }
        catch (IllegalStateException | IllegalArgumentException | SecurityException error) {
            print();
            printError(error.getMessage());
        }
    }

    public static void withdraw() {
        print("\t\tWITHDRAW");
        print();
        try {
            int amount = 0;
            while (true) {
                println("Enter amount to withdraw:");
                String amountInput = input.nextLine();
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
                print();
                println("Enter your 4-digit PIN:");
                String pinInput = input.nextLine();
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
            print();
            println("Withdrawal Successful!");
        }
        catch (IllegalStateException | IllegalArgumentException | SecurityException error) {
            print();
            printError(error.getMessage());
        }
    }

    public static void checkBalance() {
        print("\t\tCHECK BALANCE");
        print();
        try {
            int pin = 0;
            while (true) {
                println("Enter your 4-digit PIN:");
                String pinInput = input.nextLine();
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
            print();
            println("Your Current Balance is: " + balance);
        }
        catch (IllegalStateException | IllegalArgumentException | SecurityException error) {
            print();
            printError(error.getMessage());
        }
    }

    public static void transfer() {
        print("\t\tTRANSFER");
        print();
        try {
            long receiverAccount = 0;
            while (true) {
                println("Enter Receiver Account Number:");
                String receiverInput = input.nextLine();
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
                print();
                println("Enter amount to transfer:");
                String amountInput = input.nextLine();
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
                print();
                println("Enter your 4-digit PIN:");
                String pinInput = input.nextLine();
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
            print();
            println("Transfer Successful!");
        }
        catch (IllegalStateException | IllegalArgumentException | SecurityException error) {
            print();
            printError(error.getMessage());
        }
    }

    public static void changePin() {
        print("\t\tCHANGE PIN");
        print();
        try {
            int oldPin = 0;
            while (true) {
                println("Enter your Old 4-digit PIN:");
                String oldPinInput = input.nextLine();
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
                print();
                println("Enter your New 4-digit PIN:");
                String newPinInput = input.nextLine();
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
                print();
                println("Confirm your New 4-digit PIN:");
                String confirmPinInput = input.nextLine();
                try {
                    int confirmPin = Integer.parseInt(confirmPinInput);
                    if (confirmPin == newPin) {
                        break;
                    } else {
                        printError("Wrong PIN!");
                        print();
                    }
                }
                catch (NumberFormatException error) {
                    printError("Error! Please enter digits only, not letters or symbols!");
                }
            }

            bank.changePin(oldPin, newPin);
            print();
            println("PIN Changed Successfully!");
        }
        catch (IllegalStateException | IllegalArgumentException | SecurityException error) {
            print();
            printError(error.getMessage());
        }
    }

    public static void logout() {
        bank.logout();
        println("Logged Out Successfully!");
    }
}

import javax.swing.JOptionPane;

public class MainApplicationUpgrade {
    private static Diary diary = null;
    private static Diaries diaries = new Diaries();

    public static void main(String[] args) {
        println("\t\tWELCOME TO OPZZY DIARY");

        while (true) {
            String menu = """
                           DIARY MENU
            ===========================================
            1. Create Account.
            2. Lock Diary.
            3. Unlock Diary.
            4. Create Entry.
            5. Find Entry.
            6. Update Entry.
            7. Delete Entry.
            8. Delete Account.
            0. Exit
            =============================================
            Enter your choice:
            """;

            String choice = input(menu);

            if (choice == null || choice.equals("0")) {
                println("Thank you for using our opzzy diary!");
                break;
            }

            switch (choice) {
                case "1" -> {
                    createAccount();
                }
                case "2" -> {
                    lockDiary();
                }
                case "3" -> {
                    unlockDiary();
                }
                case "4" -> {
                    createEntry();
                }
                case "5" -> {
                    findEntry();
                }
                case "6" -> {
                    updateEntry();
                }
                case "7" -> {
                    deleteEntry();
                }
                case "8" -> {
                    deleteAccount();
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

    private static void verifyDiaryExists() {
        if (diary == null) {
            throw new IllegalStateException("Please create an account first!");
        }
    }

    public static void createAccount() {
        try {
            String userName = input("CREATE ACCOUNT\n\nEnter your name:");
            if (userName == null) return;

            String password = input("Enter your Password:");
            if (password == null) return;

            while (true) {
                String confirmPassword = input("Confirm your Password:");
                if (confirmPassword == null) return;

                if (confirmPassword.equals(password)) {
                    break;
                } else {
                    printError("Wrong Password!");
                }
            }

            diaries.add(userName, password);
            diary = diaries.findByUsername(userName);
            println("Account Created!");
        }
        catch (IllegalArgumentException error) {
            printError(error.getMessage());
        }
    }

    public static void lockDiary() {
        try {
            verifyDiaryExists();
            diary.lockDiary();
            println("Diary Locked!");
        }
        catch (IllegalStateException error) {
            printError(error.getMessage());
        }
    }

    public static void unlockDiary() {
        try {
            verifyDiaryExists();
            String password = input("UNLOCK DIARY\n\nEnter your Password:");
            if (password == null) return;

            diary.unlockDiary(password);
            println("Diary Unlocked!");
        }
        catch (IllegalStateException | IllegalArgumentException | SecurityException error) {
            printError(error.getMessage());
        }
    }

    public static void createEntry() {
        try {
            verifyDiaryExists();
            String title = input("CREATE ENTRY\n\nEnter Title:");
            if (title == null) return;

            String body = input("Enter Body:");
            if (body == null) return;

            diary.createEntry(title, body);
            println("Entry Created!");
        }
        catch (IllegalStateException | IllegalArgumentException error) {
            printError(error.getMessage());
        }
    }

    public static void findEntry() {
        try {
            verifyDiaryExists();
            int userId = 0;
            while (true) {
                String idInput = input("FIND ENTRY\n\nEnter Entry Id:");
                if (idInput == null) return;
                try {
                    int id = Integer.parseInt(idInput);
                    userId = id;
                    break;
                }
                catch (NumberFormatException error) {
                    printError("Error! Please enter digits only, not letters or symbols!");
                }
            }

            Entry found = diary.findEntryById(userId);
            String entryDetails = """
                    Entry Date: %s
                    Entry ID: %d
                    Entry Title: %s
                    Entry Body: %s
                    """.formatted(
                    found.getDateCreated(),
                    found.getId(),
                    found.getTitle(),
                    found.getBody()
            );
            println(entryDetails);
        }
        catch (IllegalStateException | IllegalArgumentException error) {
            printError(error.getMessage());
        }
    }

    public static void updateEntry() {
        try {
            verifyDiaryExists();
            int userId = 0;
            while (true) {
                String userIdInput = input("UPDATE ENTRY\n\nEnter Entry Id:");
                if (userIdInput == null) return;
                try {
                    int id = Integer.parseInt(userIdInput);
                    userId = id;
                    break;
                }
                catch (NumberFormatException error) {
                    printError("Error! Please enter digits only, not letters or symbols!");
                }
            }

            String titleInput = input("Enter Title:");
            if (titleInput == null) return;

            String bodyInput = input("Enter Body:");
            if (bodyInput == null) return;

            diary.updateEntry(userId, titleInput, bodyInput);
            println("Entry Updated!");
        }
        catch (IllegalStateException | IllegalArgumentException error) {
            printError(error.getMessage());
        }
    }

    public static void deleteEntry() {
        try {
            verifyDiaryExists();
            int userId = 0;
            while (true) {
                String userIdInput = input("DELETE ENTRY\n\nEnter Entry Id:");
                if (userIdInput == null) return;
                try {
                    int id = Integer.parseInt(userIdInput);
                    userId = id;
                    break;
                }
                catch (NumberFormatException error) {
                    printError("Error! Please enter digits only, not letters or symbols!");
                }
            }

            diary.deleteEntry(userId);
            println("Entry Deleted!");
        }
        catch (IllegalStateException | IllegalArgumentException error) {
            printError(error.getMessage());
        }
    }

    public static void deleteAccount() {
        try {
            verifyDiaryExists();
            while (true) {
                String userName = input("DELETE ACCOUNT\n\nEnter your Username:");
                if (userName == null) return;

                String password = input("Enter your Password:");
                if (password == null) return;

                String answer = input("Are You Sure You Want To Delete your Account? YES/NO:");
                if (answer == null) return;

                if (answer.equalsIgnoreCase("YES")) {
                    diaries.delete(userName, password);
                    diary = null;
                    println("Account Deleted!");
                    break;
                }
                else if (answer.equalsIgnoreCase("NO")) {
                    break;
                }
                else {
                    printError("Invalid Choice! YES/NO");
                }
            }
        }
        catch (IllegalStateException | IllegalArgumentException | SecurityException error) {
            printError(error.getMessage());
        }
    }
}

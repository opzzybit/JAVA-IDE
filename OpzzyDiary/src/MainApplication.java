import java.util.Scanner;

public class MainApplication {
    private  static Diary diary = null;
    private  static Diaries diaries = new Diaries();
    private  static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        print("\t\tWELCOME TO OPZZY DIARY");
        print();
        while(true){
            print();
            String menu = """
                             DIARY MENU
                ===========================================
                1. Create Account.
                
                2. Lock Diary.
                
                3. Unlock Diary.
                
                4. create Entry.
                
                5. Find Entry.
                
                6. Update Entry.
                
                7. Delete Entry.
                
                8. Delete Account.
                
                0. Exit
                =============================================
                """;
            print(menu);

            print();
            println("Enter your choice:");
            String choice = input.nextLine();
            print();
            if (choice.equals("0")) {
                println("Thank you for using our opzzy diary!");
                break;
            }

            switch (choice) {
                case "1" -> {
                    CreateAccount();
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
                    print("Invalid choice, please enter from 0-8");
                }
            }
        }
    }

    public static void print(Object printOUt) {
        System.out.print(printOUt);
    }
    public static void print(){
        System.out.println();
    }
    public static void println(Object printOUt){
        System.out.println(printOUt);
    }

    public static void CreateAccount() {
        print("\t\tCREATE ACCOUNT");

        print();
        println("Enter your name:");
        String userName = input.nextLine();

        print();
        println("Enter your Password");
        String password = input.nextLine();

        while (true) {
            println("Confirm your Password");
            String confirmPassword = input.nextLine();
            if (confirmPassword.equals(password)) {
                break;
            } else {
                println("Wrong Password!");
                print();
            }
        }
        diaries.add(userName,password);
        diary = diaries.findByUsername(userName);
        print("Account Created!");
    }

    public static void lockDiary() {
        diary.lockDiary();
        print("Diary Locked!");
    }

    public static void unlockDiary() {
        print("\t\tUNLOCK DIARY");
        print();
        println("Enter your Password");
        try {
            String password = input.nextLine();

            diary.unlockDiary(password);

            print();
            println("Diary Unlocked!");
        }
        catch (IllegalArgumentException error) {
            print();
            println(error.getMessage());
        }
    }

    public static  void createEntry(){
        print("\t\tCREATE ENTRY");
        print();
        try{
            println("Enter Title:");
            String title = input.nextLine();
            print();
            println("Enter Body:");
            String body = input.nextLine();

            diary.createEntry(title,body);
            print("Entry Created!");
        }
        catch (IllegalArgumentException error) {
            print();
            print(error.getMessage());
        }
    }

    public static  void findEntry(){
        print("\t\tFIND ENTRY");
        print();
        try{
            println("Enter Entry Id");
            String idInput = input.nextLine();
            int id = 0;
            while(true) {
                try {
                    int entryId = Integer.parseInt(idInput);
                    id = entryId;
                    break;
                }
                catch (NumberFormatException error) {
                    System.out.println(error.getMessage());
                }
            }
            Entry found = diary.findEntryById(id);
            println("Entry Date "+found.getDateCreated());
            println("Entry ID : " + found.getId());
            println("Entry Title : " + found.getTitle());
            println("Entry Body : " + found.getBody());
        }
        catch (IllegalArgumentException error) {
            print();
            print(error.getMessage());
        }
    }

    public static  void updateEntry(){
        print("\t\tUPDATE ENTRY");
        print();
        try{
            println("Enter entry Id");
            String userIdInput = input.nextLine();
            print();
            int UserId = 0;
            while(true) {
                try {
                    int UserEntryId = Integer.parseInt(userIdInput);
                    UserId = UserEntryId;
                    break;
                }
                catch (NumberFormatException error) {
                    System.out.println(error.getMessage());
                }
            }
            println("Enter Title:");
            String titleInput = input.nextLine();
            print();
            println("Enter Body:");
            String bodyInput = input.nextLine();

            diary.updateEntry(UserId,titleInput,bodyInput);
            print("Entry Updated!");
        }
        catch (IllegalArgumentException error) {
            print();
            print(error.getMessage());
        }
    }

    public static  void deleteEntry(){
        print("\t\tDelete Entry");
        print();
        try{
            println("Enter entry user Id");
            String userId = input.nextLine();
            print();
            int UserId = 0;
            while(true) {
                try {
                    int id = Integer.parseInt(userId);
                    UserId = id;
                    break;
                }
                catch (NumberFormatException error) {
                    System.out.println(error.getMessage());
                }
            }
            diary.deleteEntry(UserId);
            print("Entry Deleted!");
        }
        catch (IllegalArgumentException error) {
            print();
            print(error.getMessage());
        }
    }

    public static  void deleteAccount(){
        print("\t\tDelete Account");
        print();
        while(true) {
            println("Enter your Username:");
            String userName = input.nextLine();
            println("Enter your Password:");
            String password = input.nextLine();
            print();
            println("Are You Sure You Want To Delete your Account? YES/NO:");
            String answer = input.nextLine();
            if (answer.equalsIgnoreCase("YES")) {
                diaries.delete(userName,password);
                print("Account Deleted!");
            }
            else if (answer.equalsIgnoreCase("NO")) {
                break;
            }
            else {
                print("Invalid Choice! YES/NO");
            }
        }
    }




}

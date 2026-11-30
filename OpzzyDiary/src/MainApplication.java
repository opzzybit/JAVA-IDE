import java.util.Scanner;

public class MainApplication {
    public static void main(String[] args) {
        String menu = """
             WELCOME TO THE OPZZY DIARY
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
        System.out.println(menu);
        System.out.println("Enter your choice:");
        Scanner input = new Scanner(System.in);
        String choice = input.nextLine();
        if(choice.equals("0")){
                break;
        }
        else{
                System.out.println();
                System.err.println("ENJOY !!!!!!");
            }


        switch (choice) {
            case "1":


        }

    }
}

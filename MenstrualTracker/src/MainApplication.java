import java.util.Scanner;

public class MainApplication {
    private static MenstrualTracker tracker = null;
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        print();
        print("\t\tWELCOME TO OPZZY MENSTRUAL TRACKER");
        print();

        while (true) {
            print();
            String menu = """
                       OPZZY MENSTRUAL TRACKER MENU
                ===========================================
                1. Enter Cycle Details.

                2. View Full Cycle Summary.

                3. Check Next Period Date.

                4. Check Ovulation Date.

                5. Check Fertile Window.

                6. Check Cycle Phase for a Specific Day.

                0. Exit.
                =============================================
                """;
            print(menu);

            print();
            println("Enter your choice:");
            String choice = input.nextLine();
            print();

            if (choice.equals("0")) {
                println("Thank you for using Opzzy Menstrual Tracker!");
                break;
            }

            switch (choice) {
                case "1" -> enterCycleDetails();
                case "2" -> viewFullCycleSummary();
                case "3" -> checkNextPeriodDate();
                case "4" -> checkOvulationDate();
                case "5" -> checkFertileWindow();
                case "6" -> checkCyclePhase();
                default -> printError("Invalid choice, please enter from 0-6");
            }
        }
    }

    public static void print(Object printOut) {
        System.out.print(printOut);
    }

    public static void print() {
        System.out.println();
    }

    public static void println(Object printOut) {
        System.out.println(printOut);
    }

    public static void printError(Object printOut) {
        System.err.println(printOut);
    }

    private static void verifyTrackerCreated() {
        if (tracker == null) {
            throw new IllegalStateException("Please enter your cycle details first (Option 1)!");
        }
    }

    public static void enterCycleDetails() {
        print("\t\tENTER CYCLE DETAILS");
        print();
        try {
            int cycleDate = readInt("Enter the start day of your last period (1 - 31):");
            int cycleLength = readInt("Enter your average cycle length in days (21 - 35):");
            int periodDuration = readInt("Enter how many days your period lasts (2 - 8):");

            tracker = new MenstrualTracker(cycleDate, cycleLength, periodDuration);

            print();
            println("Cycle details saved successfully!");
        } catch (IllegalArgumentException error) {
            print();
            printError(error.getMessage());
        }
    }

    public static void viewFullCycleSummary() {
        print("\t\tFULL CYCLE SUMMARY");
        print();
        try {
            verifyTrackerCreated();

            String summary = """
                    ===========================================
                    Last Period Start Date : Day %d
                    Period End Date        : Day %d
                    Cycle Length           : %d days
                    Period Duration        : %d days
                    Ovulation Day          : Day %d of your cycle (Date: Day %d)
                    Fertile Window         : Day %d to Day %d
                    Next Period Date       : Day %d
                    ===========================================
                    """;

            System.out.printf(
                    summary,
                    tracker.getCycleDate(),
                    tracker.getPeriodEndDate(),
                    tracker.getCycleLength(),
                    tracker.getPeriodDuration(),
                    tracker.getOvulationDay(),
                    tracker.getOvulationDate(),
                    tracker.getFertileWindowStart(),
                    tracker.getFertileWindowEnd(),
                    tracker.getNextPeriodDate()
            );
        } catch (IllegalStateException error) {
            print();
            printError(error.getMessage());
        }
    }

    public static void checkNextPeriodDate() {
        print("\t\tNEXT PERIOD DATE");
        print();
        try {
            verifyTrackerCreated();
            println("Your next period is expected on Day " + tracker.getNextPeriodDate() + ".");
        } catch (IllegalStateException error) {
            print();
            printError(error.getMessage());
        }
    }

    public static void checkOvulationDate() {
        print("\t\tOVULATION DATE");
        print();
        try {
            verifyTrackerCreated();
            println("Your ovulation is on Day " + tracker.getOvulationDay() + " of your cycle (Calendar Day " + tracker.getOvulationDate() + ").");
        } catch (IllegalStateException error) {
            print();
            printError(error.getMessage());
        }
    }

    public static void checkFertileWindow() {
        print("\t\tFERTILE WINDOW");
        print();
        try {
            verifyTrackerCreated();
            println("Your fertile window is from Day " + tracker.getFertileWindowStart() + " to Day " + tracker.getFertileWindowEnd() + ".");
        } catch (IllegalStateException error) {
            print();
            printError(error.getMessage());
        }
    }

    public static void checkCyclePhase() {
        print("\t\tCHECK CYCLE PHASE");
        print();
        try {
            verifyTrackerCreated();

            int dayOfCycle = readInt("Enter the day of your cycle to check (1 - " + tracker.getCycleLength() + "):");
            String phase = tracker.checkCyclePhase(dayOfCycle);

            print();
            println("Day " + dayOfCycle + " is in your: " + phase);
        } catch (IllegalStateException | IllegalArgumentException error) {
            print();
            printError(error.getMessage());
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            print();
            println(prompt);
            String value = input.nextLine();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException error) {
                printError("Please enter digits only, not letters or symbols!");
            }
        }
    }
}

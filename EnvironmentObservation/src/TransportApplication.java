import java.util.ArrayList;
import java.util.Scanner;

public class TransportApplication {

    private static final ArrayList<Danfo> danfoList = new ArrayList<>();
    private static final ArrayList<KekeNapep> kekeList = new ArrayList<>();
    private static final ArrayList<BrtBus> brtList = new ArrayList<>();
    private static final Scanner input = new Scanner(System.in);

    /*=========================================================================
                                  MAIN ENTRY POINT
     =========================================================================*/

    public static void main(String[] args) {
        println();
        println("\t\tWELCOME TO OPZZY TRANSPORT SYSTEM");

        while (true) {
            String roleMenu = """
                             SELECT USER ROLE
                ===========================================
                1. Driver (Register & Operate Vehicle).
                2. Passenger (Board & Pay Fare).
                0. Exit.
                =============================================
                """;
            String choice = readMenuChoice(roleMenu);

            switch (choice) {
                case "1" -> driverRoleMenu();
                case "2" -> passengerMenu();
                case "0" -> {
                    println("Thank you for using Opzzy Transport System!");
                    return;
                }
                default -> printError("Invalid choice, please enter from 0-2");
            }
        }
    }

    /*=========================================================================
                                  NAVIGATION MENUS
     =========================================================================*/

    public static void driverRoleMenu() {
        while (true) {
            String menu = """
                             DRIVER PORTAL
                ===========================================
                1. Register New Vehicle.
                2. Operate Existing Registered Vehicle.
                0. Back to Role Menu.
                =============================================
                """;
            String choice = readMenuChoice(menu);

            switch (choice) {
                case "1" -> driverRegistrationMenu();
                case "2" -> selectRegisteredVehicleToOperate();
                case "0" -> {
                    return;
                }
                default -> printError("Invalid choice, please enter from 0-2");
            }
        }
    }

    public static void driverRegistrationMenu() {
        while (true) {
            String menu = """
                         DRIVER VEHICLE REGISTRATION
                ===========================================
                1. Register Danfo.
                2. Register Keke Napep.
                3. Register BRT Bus.
                0. Back.
                =============================================
                """;
            String choice = readMenuChoice(menu, "Choose vehicle type to register:");

            switch (choice) {
                case "1" -> registerDanfo();
                case "2" -> registerKeke();
                case "3" -> registerBrt();
                case "0" -> {
                    return;
                }
                default -> printError("Invalid choice, please enter from 0-3");
            }
        }
    }

    public static void selectRegisteredVehicleToOperate() {
        while (true) {
            String menu = """
                           SELECT VEHICLE CATEGORY
                ===========================================
                1. Danfo (%d registered).
                2. Keke Napep (%d registered).
                3. BRT Bus (%d registered).
                0. Back.
                =============================================
                """.formatted(danfoList.size(), kekeList.size(), brtList.size());
            String choice = readMenuChoice(menu);

            switch (choice) {
                case "1" -> {
                    Danfo selected = chooseDanfoFromList();
                    if (selected != null) {
                        danfoDriverMenu(selected);
                    }
                }
                case "2" -> {
                    KekeNapep selected = chooseKekeFromList();
                    if (selected != null) {
                        kekeDriverMenu(selected);
                    }
                }
                case "3" -> {
                    BrtBus selected = chooseBrtFromList();
                    if (selected != null) {
                        brtDriverMenu(selected);
                    }
                }
                case "0" -> {
                    return;
                }
                default -> printError("Invalid choice, please enter from 0-3");
            }
        }
    }

    public static void passengerMenu() {
        while (true) {
            String menu = """
                              PASSENGER MENU
                ===========================================
                1. Board Danfo (%d available).
                2. Board Keke Napep (%d available).
                3. Board BRT Bus (%d available).
                0. Back to Role Menu.
                =============================================
                """.formatted(danfoList.size(), kekeList.size(), brtList.size());
            String choice = readMenuChoice(menu, "Select transport to board:");

            switch (choice) {
                case "1" -> {
                    Danfo selected = chooseDanfoFromList();
                    if (selected != null) {
                        printDanfoDetails(selected);
                        confirmDanfoPayment(selected);
                    }
                }
                case "2" -> {
                    KekeNapep selected = chooseKekeFromList();
                    if (selected != null) {
                        printKekeDetails(selected);
                        confirmKekePayment(selected);
                    }
                }
                case "3" -> {
                    BrtBus selected = chooseBrtFromList();
                    if (selected != null) {
                        printBrtDetails(selected);
                        confirmBrtPayment(selected);
                    }
                }
                case "0" -> {
                    return;
                }
                default -> printError("Invalid choice, please enter from 0-3");
            }
        }
    }

    /*=========================================================================
                                VEHICLE REGISTRATION
     =========================================================================*/

    public static void registerDanfo() {
        println("\t\tREGISTER DANFO");
        try {
            String plateNumber = readNonEmptyString("Enter Plate Number:");
            int capacity = readPositiveInt("Enter Seating Capacity:", "Capacity must be greater than zero.");
            String driverName = readNonEmptyString("Enter Driver Name:");
            String conductorName = readNonEmptyString("Enter Conductor Name:");
            String color = readNonEmptyString("Enter Vehicle Color:");
            String route = readNonEmptyString("Enter Route (e.g., Oshodi - Obalende):");
            double farePrice = readNonNegativeDouble("Enter Fare Price (₦):", "Fare price cannot be negative.");
            double fuelLevel = readFuelLevel("Enter Fuel Level (0 - 100):");
            boolean isEngineOn = readBoolean("Is Engine Running? (yes/no):");
            double currentSpeed = isEngineOn
                    ? readNonNegativeDouble("Enter Current Speed (km/h):", "Speed cannot be negative.")
                    : 0.0;
            boolean slidingDoor = readSlidingDoorState("Is Sliding Door Open? (yes/no):", currentSpeed);
            int currentPassengers = readPassengerCount("Enter Current Boarded Passengers:", capacity);

            Danfo newDanfo = new Danfo(
                    plateNumber, capacity, driverName, color,
                    fuelLevel, isEngineOn, currentSpeed, currentPassengers,
                    conductorName, route, slidingDoor, farePrice
            );

            danfoList.add(newDanfo);
            println("\nDanfo Registered Successfully!");
            danfoDriverMenu(newDanfo);

        } catch (IllegalArgumentException | IllegalStateException error) {
            println();
            printError("Registration Failed: " + error.getMessage());
        }
    }

    public static void registerKeke() {
        println("\t\tREGISTER KEKE NAPEP");
        try {
            String plateNumber = readNonEmptyString("Enter Plate Number:");
            int capacity = readPositiveInt("Enter Passenger Capacity (e.g., 3):", "Capacity must be greater than zero.");
            String driverName = readNonEmptyString("Enter Driver Name:");
            String color = readNonEmptyString("Enter Vehicle Color:");
            String operatingZone = readNonEmptyString("Enter Operating Zone (e.g., Kosofe / Mile 12):");
            int numberOfWheels = readKekeWheels("Enter Number of Wheels (must be 3):");
            boolean rainCover = readBoolean("Is Rain Cover Down? (yes/no):");
            boolean backSeatFull = readBoolean("Is Back Seat Full? (yes/no):");
            double fuelLevel = readFuelLevel("Enter Fuel Level (0 - 100):");
            boolean isEngineOn = readBoolean("Is Engine Running? (yes/no):");
            double currentSpeed = isEngineOn
                    ? readNonNegativeDouble("Enter Current Speed (km/h):", "Speed cannot be negative.")
                    : 0.0;
            int currentPassengers = readPassengerCount("Enter Current Boarded Passengers:", capacity);

            KekeNapep newKeke = new KekeNapep(
                    plateNumber, capacity, driverName, color,
                    fuelLevel, isEngineOn, currentSpeed, currentPassengers,
                    operatingZone, rainCover, numberOfWheels, backSeatFull
            );

            kekeList.add(newKeke);
            println("\nKeke Napep Registered Successfully!");
            kekeDriverMenu(newKeke);

        } catch (IllegalArgumentException | IllegalStateException error) {
            println();
            printError("Registration Failed: " + error.getMessage());
        }
    }

    public static void registerBrt() {
        println("\t\tREGISTER BRT BUS");
        try {
            String plateNumber = readNonEmptyString("Enter Plate Number:");
            int capacity = readPositiveInt("Enter Seating Capacity:", "Capacity must be greater than zero.");
            int standingCapacity = readNonNegativeInt("Enter Standing Capacity:", "Standing capacity cannot be negative.");
            String driverName = readNonEmptyString("Enter Driver Name:");
            String color = readNonEmptyString("Enter Vehicle Color:");
            String corridorRoute = readNonEmptyString("Enter Corridor Route (e.g., Ikorodu - TBS):");
            boolean airConditioned = readBoolean("Is Air Conditioner ON? (yes/no):");
            boolean cowryReaderActive = readBoolean("Is Cowry Card Reader Active? (yes/no):");
            double fuelLevel = readFuelLevel("Enter Fuel Level (0 - 100):");
            boolean isEngineOn = readBoolean("Is Engine Running? (yes/no):");
            double currentSpeed = isEngineOn
                    ? readNonNegativeDouble("Enter Current Speed (km/h):", "Speed cannot be negative.")
                    : 0.0;
            int currentPassengers = readPassengerCount("Enter Current Boarded Passengers:", capacity + standingCapacity);

            BrtBus newBrt = new BrtBus(
                    plateNumber, capacity, driverName, color,
                    fuelLevel, isEngineOn, currentSpeed, currentPassengers,
                    airConditioned, standingCapacity, corridorRoute, cowryReaderActive
            );

            brtList.add(newBrt);
            println("\nBRT Bus Registered Successfully!");
            brtDriverMenu(newBrt);

        } catch (IllegalArgumentException | IllegalStateException error) {
            println();
            printError("Registration Failed: " + error.getMessage());
        }
    }

    /*=========================================================================
                               DRIVER OPERATION MENUS
     =========================================================================*/

    public static void danfoDriverMenu(Danfo danfo) {
        while (true) {
            printDanfoDetails(danfo);
            String menu = """
                             DANFO DRIVER MENU
                ===========================================
                1. Start Engine.
                2. Accelerate.
                3. Brake.
                4. Open Sliding Door.
                5. Close Sliding Door.
                6. Call Passenger.
                7. Announce Bus Stop.
                8. Collect Cash Fare.
                9. Refuel.
                10. Stop Engine.
                0. Back.
                =============================================
                """;
            String choice = readMenuChoice(menu);

            try {
                switch (choice) {
                    case "1" -> danfo.startEngine();
                    case "2" -> danfo.accelerate();
                    case "3" -> danfo.brake();
                    case "4" -> danfo.slideDoorOpen();
                    case "5" -> danfo.slideDoorClose();
                    case "6" -> danfo.callPassenger();
                    case "7" -> danfo.announceBusStop();
                    case "8" -> danfo.collectCashFare();
                    case "9" -> danfo.refuel();
                    case "10" -> danfo.stopEngine();
                    case "0" -> {
                        return;
                    }
                    default -> printError("Invalid choice, please enter from 0-10");
                }
            } catch (IllegalStateException | IllegalArgumentException error) {
                println();
                printError(error.getMessage());
            }
        }
    }

    public static void kekeDriverMenu(KekeNapep keke) {
        while (true) {
            printKekeDetails(keke);
            String menu = """
                           KEKE NAPEP DRIVER MENU
                ===========================================
                1. Start Engine.
                2. Accelerate.
                3. Brake.
                4. Roll Down Rain Cover.
                5. Squeeze Through Traffic.
                6. Make Fast U-Turn.
                7. Negotiate Fare.
                8. Refuel.
                9. Stop Engine.
                0. Back.
                =============================================
                """;
            String choice = readMenuChoice(menu);

            try {
                switch (choice) {
                    case "1" -> keke.startEngine();
                    case "2" -> keke.accelerate();
                    case "3" -> keke.brake();
                    case "4" -> keke.rollDownRainCover();
                    case "5" -> keke.squeezeThroughTraffic();
                    case "6" -> keke.makeFastUTurn();
                    case "7" -> keke.negotiateFare();
                    case "8" -> keke.refuel();
                    case "9" -> keke.stopEngine();
                    case "0" -> {
                        return;
                    }
                    default -> printError("Invalid choice, please enter from 0-9");
                }
            } catch (IllegalStateException | IllegalArgumentException error) {
                println();
                printError(error.getMessage());
            }
        }
    }

    public static void brtDriverMenu(BrtBus brt) {
        while (true) {
            printBrtDetails(brt);
            String menu = """
                            BRT BUS DRIVER MENU
                ===========================================
                1. Start Engine.
                2. Accelerate.
                3. Brake.
                4. Toggle Air Conditioner.
                5. Use Dedicated Lane.
                6. Announce Next Terminal.
                7. Refuel.
                8. Stop Engine.
                0. Back.
                =============================================
                """;
            String choice = readMenuChoice(menu);

            try {
                switch (choice) {
                    case "1" -> brt.startEngine();
                    case "2" -> brt.accelerate();
                    case "3" -> brt.brake();
                    case "4" -> brt.toggleAirConditioner();
                    case "5" -> brt.useDedicatedLane();
                    case "6" -> brt.announceNextTerminal();
                    case "7" -> brt.refuel();
                    case "8" -> brt.stopEngine();
                    case "0" -> {
                        return;
                    }
                    default -> printError("Invalid choice, please enter from 0-8");
                }
            } catch (IllegalStateException | IllegalArgumentException error) {
                println();
                printError(error.getMessage());
            }
        }
    }

    /*=========================================================================
                        VEHICLE SELECTION & PASSENGER PAYMENTS
     =========================================================================*/

    public static Danfo chooseDanfoFromList() {
        if (danfoList.isEmpty()) {
            printError("No Danfo is available right now! A driver must register one first.");
            return null;
        }

        println("\t\tAVAILABLE DANFOS");
        println("=============================================");
        for (int i = 0; i < danfoList.size(); i++) {
            Danfo d = danfoList.get(i);
            println((i + 1) + ". Driver: " + d.getDriverName() + " | Plate: " + d.getPlateNumber()
                    + " | Route: " + d.getRoute() + " | Fare: ₦" + d.getFarePrice()
                    + " | Seats: " + d.getCurrentPassengerCount() + "/" + d.getCapacity());
        }
        println("0. Cancel.");
        println("=============================================");

        int selection = readInt("Select Danfo number:");
        if (selection == 0) {
            return null;
        }
        if (selection < 1 || selection > danfoList.size()) {
            printError("Invalid selection!");
            return null;
        }
        return danfoList.get(selection - 1);
    }

    public static KekeNapep chooseKekeFromList() {
        if (kekeList.isEmpty()) {
            printError("No Keke Napep is available right now! A driver must register one first.");
            return null;
        }

        println("\t\tAVAILABLE KEKE NAPEPS");
        println("=============================================");
        for (int i = 0; i < kekeList.size(); i++) {
            KekeNapep k = kekeList.get(i);
            println((i + 1) + ". Driver: " + k.getDriverName() + " | Plate: " + k.getPlateNumber()
                    + " | Zone: " + k.getOperatingZone()
                    + " | Rain Cover: " + (k.isRainCover() ? "Yes" : "No")
                    + " | Seats: " + k.getCurrentPassengerCount() + "/" + k.getCapacity());
        }
        println("0. Cancel.");
        println("=============================================");

        int selection = readInt("Select Keke Napep number:");
        if (selection == 0) {
            return null;
        }
        if (selection < 1 || selection > kekeList.size()) {
            printError("Invalid selection!");
            return null;
        }
        return kekeList.get(selection - 1);
    }

    public static BrtBus chooseBrtFromList() {
        if (brtList.isEmpty()) {
            printError("No BRT Bus is available right now! A driver must register one first.");
            return null;
        }

        println("\t\tAVAILABLE BRT BUSES");
        println("=============================================");
        for (int i = 0; i < brtList.size(); i++) {
            BrtBus b = brtList.get(i);
            int totalCap = b.getCapacity() + b.getStandingCapacity();
            println((i + 1) + ". Driver: " + b.getDriverName() + " | Plate: " + b.getPlateNumber()
                    + " | Corridor: " + b.getCorridorRoute()
                    + " | AC: " + (b.isAirConditioned() ? "ON" : "OFF")
                    + " | Passengers: " + b.getCurrentPassengerCount() + "/" + totalCap);
        }
        println("0. Cancel.");
        println("=============================================");

        int selection = readInt("Select BRT Bus number:");
        if (selection == 0) {
            return null;
        }
        if (selection < 1 || selection > brtList.size()) {
            printError("Invalid selection!");
            return null;
        }
        return brtList.get(selection - 1);
    }

    public static void confirmDanfoPayment(Danfo danfo) {
        println("\t\tDANFO FARE PAYMENT");
        try {
            println("Fare Price is ₦" + danfo.getFarePrice());
            String confirm = readLine("Enter 'yes' to confirm boarding & cash payment:");

            if (confirm.equalsIgnoreCase("yes")) {
                danfo.setCurrentPassengerCount(danfo.getCurrentPassengerCount() + 1);
                double paid = danfo.collectCashFare();
                println("Boarding & Payment Confirmed! ₦" + paid + " paid to Conductor " + danfo.getConductorName());
            } else {
                printError("Payment cancelled!");
            }
        } catch (IllegalStateException | IllegalArgumentException error) {
            println();
            printError(error.getMessage());
        }
    }

    public static void confirmKekePayment(KekeNapep keke) {
        println("\t\tKEKE NAPEP FARE PAYMENT");
        try {
            keke.negotiateFare();
            double agreedFare = readPositiveDouble("Enter agreed fare amount (₦):", "Invalid amount! Enter an amount greater than 0.");
            String confirm = readLine("Enter 'yes' to confirm boarding & payment of ₦" + agreedFare + ":");

            if (confirm.equalsIgnoreCase("yes")) {
                keke.setCurrentPassengerCount(keke.getCurrentPassengerCount() + 1);
                println("Boarding & Payment Confirmed! ₦" + agreedFare + " paid to Driver " + keke.getDriverName());
            } else {
                printError("Payment cancelled!");
            }
        } catch (IllegalArgumentException error) {
            println();
            printError(error.getMessage());
        }
    }

    public static void confirmBrtPayment(BrtBus brt) {
        println("\t\tBRT COWRY CARD PAYMENT");
        try {
            println("Corridor Route: " + brt.getCorridorRoute());
            String confirm = readLine("Enter 'yes' to confirm boarding & Cowry Card tap:");

            if (confirm.equalsIgnoreCase("yes")) {
                brt.tapCowryCard();
                brt.setCurrentPassengerCount(brt.getCurrentPassengerCount() + 1);
                println("Boarding & Payment Confirmed via Cowry Card!");
            } else {
                printError("Payment cancelled!");
            }
        } catch (IllegalStateException | IllegalArgumentException error) {
            println();
            printError(error.getMessage());
        }
    }

    /*=========================================================================
                              VEHICLE DETAIL DISPLAYS
     =========================================================================*/

    public static void printDanfoDetails(Danfo danfo) {
        println();
        String details = """
                       DANFO FULL DETAILS
            =============================================
            Plate Number:      %s
            Driver Name:       %s
            Conductor Name:    %s
            Color:             %s
            Route:             %s
            Fare Price:        ₦%.2f
            Sliding Door Open: %s
            Engine Running:    %s
            Current Speed:     %.1f km/h
            Fuel Level:        %.1f%%
            Passengers:        %d/%d
            =============================================
            """.formatted(
                danfo.getPlateNumber(),
                danfo.getDriverName(),
                danfo.getConductorName(),
                danfo.getColor(),
                danfo.getRoute(),
                danfo.getFarePrice(),
                danfo.isSlidingDoor() ? "Yes" : "No",
                danfo.isEngineOn() ? "Yes" : "No",
                danfo.getCurrentSpeed(),
                danfo.getFuelLevel(),
                danfo.getCurrentPassengerCount(),
                danfo.getCapacity()
        );
        print(details);
    }

    public static void printKekeDetails(KekeNapep keke) {
        println();
        String details = """
                     KEKE NAPEP FULL DETAILS
            =============================================
            Plate Number:      %s
            Driver Name:       %s
            Color:             %s
            Operating Zone:    %s
            Number of Wheels:  %d
            Rain Cover Down:   %s
            Back Seat Full:    %s
            Engine Running:    %s
            Current Speed:     %.1f km/h
            Fuel Level:        %.1f%%
            Passengers:        %d/%d
            =============================================
            """.formatted(
                keke.getPlateNumber(),
                keke.getDriverName(),
                keke.getColor(),
                keke.getOperatingZone(),
                keke.getNumberOfWheels(),
                keke.isRainCover() ? "Yes" : "No",
                keke.isBackSeatFull() ? "Yes" : "No",
                keke.isEngineOn() ? "Yes" : "No",
                keke.getCurrentSpeed(),
                keke.getFuelLevel(),
                keke.getCurrentPassengerCount(),
                keke.getCapacity()
        );
        print(details);
    }

    public static void printBrtDetails(BrtBus brt) {
        println();
        String details = """
                       BRT BUS FULL DETAILS
            =============================================
            Plate Number:         %s
            Driver Name:          %s
            Color:                %s
            Corridor Route:       %s
            Air Conditioned:      %s
            Standing Capacity:    %d
            Cowry Reader Active:  %s
            Engine Running:       %s
            Current Speed:        %.1f km/h
            Fuel Level:           %.1f%%
            Passengers:           %d/%d
            =============================================
            """.formatted(
                brt.getPlateNumber(),
                brt.getDriverName(),
                brt.getColor(),
                brt.getCorridorRoute(),
                brt.isAirConditioned() ? "ON" : "OFF",
                brt.getStandingCapacity(),
                brt.isCowryCardReaderActive() ? "Yes" : "No",
                brt.isEngineOn() ? "Yes" : "No",
                brt.getCurrentSpeed(),
                brt.getFuelLevel(),
                brt.getCurrentPassengerCount(),
                brt.getCapacity() + brt.getStandingCapacity()
        );
        print(details);
    }

    /*=========================================================================
                        INPUT VALIDATION & CONSOLE HELPERS
     =========================================================================*/

    private static String readMenuChoice(String menu) {
        return readMenuChoice(menu, "Enter your choice:");
    }

    private static String readMenuChoice(String menu, String prompt) {
        println();
        print(menu);
        String choice = readLine(prompt);
        println();
        return choice;
    }

    private static String readLine(String prompt) {
        println();
        println(prompt);
        return input.nextLine().trim();
    }

    public static String readNonEmptyString(String prompt) {
        while (true) {
            String value = readLine(prompt);
            if (!value.isEmpty()) {
                return value;
            }
            printError("This field cannot be empty.");
        }
    }

    public static int readInt(String prompt) {
        while (true) {
            String value = readLine(prompt);
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException error) {
                printError("Error! Please enter digits only, not letters or symbols!");
            }
        }
    }

    public static int readPositiveInt(String prompt, String errorMessage) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) {
                return value;
            }
            printError(errorMessage);
        }
    }

    public static int readNonNegativeInt(String prompt, String errorMessage) {
        while (true) {
            int value = readInt(prompt);
            if (value >= 0) {
                return value;
            }
            printError(errorMessage);
        }
    }

    public static int readKekeWheels(String prompt) {
        while (true) {
            int wheels = readInt(prompt);
            if (wheels == 3) {
                return wheels;
            }
            printError("A standard Keke Napep must have 3 wheels.");
        }
    }

    public static int readPassengerCount(String prompt, int maxCapacity) {
        while (true) {
            int passengers = readInt(prompt);
            if (passengers >= 0 && passengers <= maxCapacity) {
                return passengers;
            }
            printError("Invalid passenger count: must be between 0 and " + maxCapacity + ".");
        }
    }

    public static double readDouble(String prompt) {
        while (true) {
            String value = readLine(prompt);
            try {
                return Double.parseDouble(value);
            } catch (NumberFormatException error) {
                printError("Error! Please enter a valid number!");
            }
        }
    }

    public static double readNonNegativeDouble(String prompt, String errorMessage) {
        while (true) {
            double value = readDouble(prompt);
            if (value >= 0) {
                return value;
            }
            printError(errorMessage);
        }
    }

    public static double readPositiveDouble(String prompt, String errorMessage) {
        while (true) {
            double value = readDouble(prompt);
            if (value > 0) {
                return value;
            }
            printError(errorMessage);
        }
    }

    public static double readFuelLevel(String prompt) {
        while (true) {
            double fuel = readDouble(prompt);
            if (fuel >= 0 && fuel <= 100) {
                return fuel;
            }
            printError("Fuel level must be between 0 and 100.");
        }
    }

    public static boolean readSlidingDoorState(String prompt, double currentSpeed) {
        while (true) {
            boolean isOpen = readBoolean(prompt);
            if (!isOpen || currentSpeed <= 5.0) {
                return isOpen;
            }
            printError("Unsafe action: Cannot open sliding door while moving fast!");
        }
    }

    public static boolean readBoolean(String prompt) {
        while (true) {
            String value = readLine(prompt);
            if (value.equalsIgnoreCase("yes") || value.equalsIgnoreCase("true")) {
                return true;
            }
            if (value.equalsIgnoreCase("no") || value.equalsIgnoreCase("false")) {
                return false;
            }
            printError("Error! Please enter 'yes' or 'no'!");
        }
    }

    public static void print(Object printOut) {
        System.out.print(printOut);
    }

    public static void println() {
        System.out.println();
    }

    public static void println(Object printOut) {
        System.out.println(printOut);
    }

    public static void printError(Object printOut) {
        System.err.println(printOut);
    }
}

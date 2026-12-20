public class KekeNapep extends Vehicle {
    private String operatingZone;
    private boolean rainCover;
    private int numberOfWheels;
    private boolean backSeatFull;

    public KekeNapep(String plateNumber, int capacity, String driverName, String color,
                     double fuelLevel, boolean isEngineOn, double currentSpeed, int currentPassengerCount,
                     String operatingZone, boolean rainCover, int numberOfWheels, boolean backSeatFull) {
        super(plateNumber, capacity, driverName, color, fuelLevel, isEngineOn, currentSpeed, currentPassengerCount);
        if (numberOfWheels != 3) {
            throw new IllegalArgumentException("A standard Keke Napep must have 3 wheels.");
        }
        this.operatingZone = operatingZone;
        this.rainCover = rainCover;
        this.numberOfWheels = numberOfWheels;
        this.backSeatFull = backSeatFull;
    }

    public String getOperatingZone() { return operatingZone; }
    public void setOperatingZone(String operatingZone) { this.operatingZone = operatingZone; }

    public boolean isRainCover() { return rainCover; }
    public void setRainCover(boolean rainCover) { this.rainCover = rainCover; }

    public int getNumberOfWheels() { return numberOfWheels; }
    public void setNumberOfWheels(int numberOfWheels) {
        if (numberOfWheels != 3) {
            throw new IllegalArgumentException("A standard Keke Napep must have 3 wheels.");
        }
        this.numberOfWheels = numberOfWheels;
    }

    public boolean isBackSeatFull() { return backSeatFull; }
    public void setBackSeatFull(boolean backSeatFull) { this.backSeatFull = backSeatFull; }

    public void makeFastUTurn() {
        if (!isEngineOn()) {
            throw new IllegalStateException("Cannot make a U-turn with the engine off.");
        }
        if (getCurrentSpeed() > 30.0) {
            throw new IllegalStateException("Too fast to make a safe U-turn on 3 wheels! Slow down first.");
        }
        System.out.println("Keke making a sharp U-turn on " + numberOfWheels + " wheels!");
    }

    public void squeezeThroughTraffic() {
        if (!isEngineOn()) {
            throw new IllegalStateException("Start the engine before moving through traffic.");
        }
        System.out.println("Squeezing through tight traffic in " + operatingZone + ".");
    }

    public void rollDownRainCover() {
        if (rainCover) {
            throw new IllegalStateException("Rain cover is already rolled down.");
        }
        this.rainCover = true;
        System.out.println("Rain cover rolled down.");
    }

    public void negotiateFare() {
        System.out.println("Negotiating fare with passenger...");
    }
}

public class BrtBus extends Vehicle {
    private boolean airConditioned;
    private int standingCapacity;
    private String corridorRoute;
    private boolean cowryCardReaderActive;

    public BrtBus(String plateNumber, int capacity, String driverName, String color,
                  double fuelLevel, boolean isEngineOn, double currentSpeed, int currentPassengerCount,
                  boolean airConditioned, int standingCapacity, String corridorRoute, boolean cowryCardReaderActive) {
        super(plateNumber, capacity, driverName, color, fuelLevel, isEngineOn, currentSpeed, 0);
        if (standingCapacity < 0) {
            throw new IllegalArgumentException("Standing capacity cannot be negative.");
        }
        this.airConditioned = airConditioned;
        this.standingCapacity = standingCapacity;
        this.corridorRoute = corridorRoute;
        this.cowryCardReaderActive = cowryCardReaderActive;
        setCurrentPassengerCount(currentPassengerCount);
    }

    public boolean isAirConditioned() { return airConditioned; }
    public void setAirConditioned(boolean airConditioned) { this.airConditioned = airConditioned; }

    public int getStandingCapacity() { return standingCapacity; }
    public void setStandingCapacity(int standingCapacity) {
        if (standingCapacity < 0) {
            throw new IllegalArgumentException("Standing capacity cannot be negative.");
        }
        if (getCurrentPassengerCount() > (getCapacity() + standingCapacity)) {
            throw new IllegalArgumentException("New total capacity cannot be less than current passengers.");
        }
        this.standingCapacity = standingCapacity;
    }

    public String getCorridorRoute() { return corridorRoute; }
    public void setCorridorRoute(String corridorRoute) { this.corridorRoute = corridorRoute; }

    public boolean isCowryCardReaderActive() { return cowryCardReaderActive; }
    public void setCowryCardReaderActive(boolean cowryCardReaderActive) { this.cowryCardReaderActive = cowryCardReaderActive; }

    @Override
    public void setCurrentPassengerCount(int currentPassengerCount) {
        int totalCapacity = getCapacity() + standingCapacity;
        if (currentPassengerCount < 0 || currentPassengerCount > totalCapacity) {
            throw new IllegalArgumentException("Invalid passenger count: exceeds total BRT capacity of " + totalCapacity);
        }
        super.setCurrentPassengerCount(Math.min(currentPassengerCount, getCapacity()));
    }

    @Override
    public void quantityOfBoardedPassenger() {
        int totalCapacity = getCapacity() + standingCapacity;
        System.out.println("Current passengers onboard: " + getCurrentPassengerCount() + "/" + totalCapacity + " (Seated + Standing)");
    }

    public void toggleAirConditioner() {
        if (!isEngineOn()) {
            throw new IllegalStateException("Cannot operate AC while the bus engine is off.");
        }
        this.airConditioned = !this.airConditioned;
        System.out.println("BRT Air Conditioner is now " + (airConditioned ? "ON" : "OFF") + ".");
    }

    public void announceNextTerminal() {
        System.out.println("Automated voice: Approaching next terminal along " + corridorRoute + ".");
    }

    public void tapCowryCard() {
        if (!cowryCardReaderActive) {
            throw new IllegalStateException("Payment failed: Cowry card reader is currently offline.");
        }
        System.out.println("Cowry card tapped. Payment successful!");
    }

    public void useDedicatedLane() {
        if (!isEngineOn()) {
            throw new IllegalStateException("Cannot enter dedicated BRT lane with engine off.");
        }
        System.out.println("Driving on the dedicated BRT corridor lane.");
    }
}

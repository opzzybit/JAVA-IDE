public class Danfo extends Vehicle {
    private String conductorName;
    private String route;
    private boolean slidingDoor;
    private double farePrice;

    public Danfo(String plateNumber, int capacity, String driverName, String color,
                 double fuelLevel, boolean isEngineOn, double currentSpeed, int currentPassengerCount,
                 String conductorName, String route, boolean slidingDoor, double farePrice) {
        super(plateNumber, capacity, driverName, color, fuelLevel, isEngineOn, currentSpeed, currentPassengerCount);
        if (farePrice < 0) {
            throw new IllegalArgumentException("Fare price cannot be negative.");
        }
        this.conductorName = conductorName;
        this.route = route;
        this.slidingDoor = slidingDoor;
        this.farePrice = farePrice;
    }

    public String getConductorName() { return conductorName; }
    public void setConductorName(String conductorName) { this.conductorName = conductorName; }

    public String getRoute() { return route; }
    public void setRoute(String route) { this.route = route; }

    public boolean isSlidingDoor() { return slidingDoor; }
    public void setSlidingDoor(boolean slidingDoor) {
        if (slidingDoor && getCurrentSpeed() > 5.0) {
            throw new IllegalStateException("Unsafe action: Cannot open sliding door while moving fast!");
        }
        this.slidingDoor = slidingDoor;
    }

    public double getFarePrice() { return farePrice; }
    public void setFarePrice(double farePrice) {
        if (farePrice < 0) {
            throw new IllegalArgumentException("Fare price cannot be negative.");
        }
        this.farePrice = farePrice;
    }

    public void callPassenger() {
        if (getCurrentPassengerCount() >= getCapacity()) {
            throw new IllegalStateException("Danfo is already full! Cannot call more passengers.");
        }
        System.out.println(conductorName + " shouting: Enter with your change! Going to " + route + "!");
    }

    public void slideDoorOpen() {
        if (slidingDoor) {
            throw new IllegalStateException("Sliding door is already open.");
        }
        if (getCurrentSpeed() > 5.0) {
            throw new IllegalStateException("Unsafe action: Cannot open sliding door while moving fast!");
        }
        this.slidingDoor = true;
        System.out.println("Danfo sliding door opened.");
    }

    public void slideDoorClose() {
        if (!slidingDoor) {
            throw new IllegalStateException("Sliding door is already closed.");
        }
        this.slidingDoor = false;
        System.out.println("Danfo sliding door slammed shut.");
    }

    public void announceBusStop() {
        System.out.println("Owa o! Next bus stop on " + route + "!");
    }

    public double collectCashFare() {
        if (getCurrentPassengerCount() == 0) {
            throw new IllegalStateException("No passengers onboard to collect fare from.");
        }
        System.out.println("Collected cash fare of ₦" + farePrice);
        return farePrice;
    }
}

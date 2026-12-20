public class Vehicle {
    private String plateNumber;
    private int capacity;
    private String driverName;
    private String color;
    private double fuelLevel;
    private boolean isEngineOn;
    private double currentSpeed;
    private int currentPassengerCount;

    public Vehicle(String plateNumber, int capacity, String driverName, String color,
                   double fuelLevel, boolean isEngineOn, double currentSpeed, int currentPassengerCount) {
        if (plateNumber == null || plateNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Plate number cannot be empty.");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero.");
        }
        if (fuelLevel < 0 || fuelLevel > 100) {
            throw new IllegalArgumentException("Fuel level must be between 0 and 100.");
        }
        if (currentSpeed < 0) {
            throw new IllegalArgumentException("Speed cannot be negative.");
        }
        if (!isEngineOn && currentSpeed > 0) {
            throw new IllegalStateException("Vehicle cannot have speed greater than 0 while engine is off.");
        }
        if (currentPassengerCount < 0 || currentPassengerCount > capacity) {
            throw new IllegalArgumentException("Passenger count cannot be negative or exceed capacity.");
        }

        this.plateNumber = plateNumber;
        this.capacity = capacity;
        this.driverName = driverName;
        this.color = color;
        this.fuelLevel = fuelLevel;
        this.isEngineOn = isEngineOn;
        this.currentSpeed = currentSpeed;
        this.currentPassengerCount = currentPassengerCount;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        if (plateNumber == null || plateNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Plate number cannot be empty.");
        }
        this.plateNumber = plateNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero.");
        }
        if (currentPassengerCount > capacity) {
            throw new IllegalArgumentException("New capacity cannot be less than current passenger count.");
        }
        this.capacity = capacity;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getFuelLevel() {
        return fuelLevel;
    }

    public void setFuelLevel(double fuelLevel) {
        if (fuelLevel < 0 || fuelLevel > 100) {
            throw new IllegalArgumentException("Fuel level must be between 0 and 100.");
        }
        this.fuelLevel = fuelLevel;
    }

    public boolean isEngineOn() {
        return isEngineOn;
    }

    public void setEngineOn(boolean engineOn) {
        if (!engineOn && currentSpeed > 0) {
            throw new IllegalStateException("Cannot turn off engine while vehicle is moving.");
        }
        this.isEngineOn = engineOn;
    }

    public double getCurrentSpeed() {
        return currentSpeed;
    }

    public void setCurrentSpeed(double currentSpeed) {
        if (currentSpeed < 0) {
            throw new IllegalArgumentException("Speed cannot be negative.");
        }
        if (!isEngineOn && currentSpeed > 0) {
            throw new IllegalStateException("Cannot set speed above 0 while engine is off.");
        }
        this.currentSpeed = currentSpeed;
    }

    public int getCurrentPassengerCount() {
        return currentPassengerCount;
    }

    public void setCurrentPassengerCount(int currentPassengerCount) {
        if (currentPassengerCount < 0 || currentPassengerCount > capacity) {
            throw new IllegalArgumentException("Invalid passenger count: exceeds vehicle capacity of " + capacity);
        }
        this.currentPassengerCount = currentPassengerCount;
    }

    public void startEngine() {
        if (fuelLevel <= 0) {
            throw new IllegalStateException("Cannot start engine: Fuel tank is empty!");
        }
        if (isEngineOn) {
            throw new IllegalStateException("Engine is already running.");
        }
        this.isEngineOn = true;
        System.out.println("Engine started.");
    }

    public void stopEngine() {
        if (!isEngineOn) {
            throw new IllegalStateException("Engine is already off.");
        }
        if (currentSpeed > 0) {
            throw new IllegalStateException("Cannot turn off engine while vehicle is still moving!");
        }
        this.isEngineOn = false;
        System.out.println("Engine stopped.");
    }

    public void accelerate() {
        if (!isEngineOn) {
            throw new IllegalStateException("Cannot accelerate: Engine is OFF.");
        }
        if (fuelLevel <= 0) {
            throw new IllegalStateException("Cannot accelerate: Out of fuel.");
        }
        this.currentSpeed += 10;
        this.fuelLevel = Math.max(0, this.fuelLevel - 1.5);
        System.out.println("Accelerating. Current speed: " + currentSpeed + " km/h");
    }

    public void brake() {
        if (currentSpeed == 0) {
            throw new IllegalStateException("Vehicle is already stationary.");
        }
        this.currentSpeed = Math.max(0, this.currentSpeed - 10);
        System.out.println("Braking. Current speed: " + currentSpeed + " km/h");
    }

    public void horn() {
        System.out.println("Beep! Beep!");
    }

    public void refuel() {
        if (isEngineOn) {
            throw new IllegalStateException("Turn off the engine before refueling!");
        }
        this.fuelLevel = 100.0;
        System.out.println("Vehicle refueled to 100%.");
    }

    public void quantityOfBoardedPassenger() {
        System.out.println("Current passengers onboard: " + currentPassengerCount + "/" + capacity);
    }
}

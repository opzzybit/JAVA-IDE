import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VehicleTest {

    private Danfo danfo;
    private KekeNapep keke;
    private BrtBus brt;

    @BeforeEach
    public void setUp() {
        danfo = new Danfo("LSD-452-XY", 14, "Baba Tunde", "Yellow",
                60.0, false, 0.0, 10, "Segun", "Oshodi - Obalende", false, 500.0);

        keke = new KekeNapep("KJA-112-AB", 3, "Musa", "Yellow",
                45.0, false, 0.0, 2, "Kosofe / Mile 12", false, 3, false);

        brt = new BrtBus("LND-900-BRT", 45, "Chinedu", "Blue",
                85.0, false, 0.0, 38, false, 20, "Ikorodu - TBS", true);
    }

    @Test
    public void testThatVehiclesExist() {
        assertNotNull(danfo);
        assertNotNull(keke);
        assertNotNull(brt);
    }

    @Test
    public void testThatEngineCanBeStartedAndStopped() {
        assertFalse(danfo.isEngineOn());

        danfo.startEngine();
        assertTrue(danfo.isEngineOn());

        danfo.stopEngine();
        assertFalse(danfo.isEngineOn());
    }

    @Test
    public void testThatIfEngineIsStartedWithEmptyFuel_ItThrowsAnException() {
        try {
            danfo.setFuelLevel(0.0);
            danfo.startEngine();
        } catch (IllegalStateException error) {
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatIfEngineIsStartedWhenAlreadyRunning_ItThrowsAnException() {
        try {
            danfo.startEngine();
            danfo.startEngine();
        } catch (IllegalStateException error) {
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatVehicleCanAccelerateAndBrake() {
        danfo.startEngine();
        danfo.accelerate();
        assertEquals(10.0, danfo.getCurrentSpeed());
        assertEquals(58.5, danfo.getFuelLevel());

        danfo.brake();
        assertEquals(0.0, danfo.getCurrentSpeed());
    }

    @Test
    public void testThatIfVehicleAcceleratesWithEngineOff_ItThrowsAnException() {
        try {
            danfo.accelerate();
        } catch (IllegalStateException error) {
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatIfEngineIsStoppedWhileMoving_ItThrowsAnException() {
        try {
            danfo.startEngine();
            danfo.accelerate();
            danfo.stopEngine();
        } catch (IllegalStateException error) {
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatVehicleCanRefuelWhenEngineIsOff() {
        danfo.refuel();
        assertEquals(100.0, danfo.getFuelLevel());
    }

    @Test
    public void testThatIfVehicleRefuelsWhileEngineIsOn_ItThrowsAnException() {
        try {
            danfo.startEngine();
            danfo.refuel();
        } catch (IllegalStateException error) {
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatPassengerCountCannotExceedCapacity() {
        try {
            danfo.setCurrentPassengerCount(20);
        } catch (IllegalArgumentException error) {
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatDanfoSlidingDoorCanOpenAndClose() {
        assertFalse(danfo.isSlidingDoor());

        danfo.slideDoorOpen();
        assertTrue(danfo.isSlidingDoor());

        danfo.slideDoorClose();
        assertFalse(danfo.isSlidingDoor());
    }

    @Test
    public void testThatIfDanfoOpensDoorWhileMovingFast_ItThrowsAnException() {
        try {
            danfo.startEngine();
            danfo.accelerate();
            danfo.slideDoorOpen();
        } catch (IllegalStateException error) {
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatDanfoCanCollectCashFareWhenPassengersAreOnboard() {
        double collected = danfo.collectCashFare();
        assertEquals(500.0, collected);
    }

    @Test
    public void testThatIfDanfoCollectsFareWithZeroPassengers_ItThrowsAnException() {
        try {
            danfo.setCurrentPassengerCount(0);
            danfo.collectCashFare();
        } catch (IllegalStateException error) {
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatIfDanfoCallsPassengersWhenFull_ItThrowsAnException() {
        try {
            danfo.setCurrentPassengerCount(14);
            danfo.callPassenger();
        } catch (IllegalStateException error) {
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatKekeNapepMustHave3Wheels() {
        try {
            keke.setNumberOfWheels(4);
        } catch (IllegalArgumentException error) {
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatKekeCanRollDownRainCover() {
        assertFalse(keke.isRainCover());

        keke.rollDownRainCover();
        assertTrue(keke.isRainCover());
    }

    @Test
    public void testThatIfKekeMakesUTurnAtHighSpeed_ItThrowsAnException() {
        try {
            keke.startEngine();
            keke.accelerate();
            keke.accelerate();
            keke.accelerate();
            keke.accelerate();
            keke.makeFastUTurn();
        } catch (IllegalStateException error) {
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatBrtAirConditionerTogglesWhenEngineIsOn() {
        assertFalse(brt.isAirConditioned());

        brt.startEngine();
        brt.toggleAirConditioner();
        assertTrue(brt.isAirConditioned());

        brt.toggleAirConditioner();
        assertFalse(brt.isAirConditioned());
    }

    @Test
    public void testThatIfBrtTogglesAirConditionerWhileEngineIsOff_ItThrowsAnException() {
        try {
            brt.toggleAirConditioner();
        } catch (IllegalStateException error) {
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatIfBrtTapsCowryCardWhenReaderIsOffline_ItThrowsAnException() {
        try {
            brt.setCowryCardReaderActive(false);
            brt.tapCowryCard();
        } catch (IllegalStateException error) {
            System.err.println(error.getMessage());
        }
    }

    @Test
    public void testThatIfBrtEntersDedicatedLaneWithEngineOff_ItThrowsAnException() {
        try {
            brt.useDedicatedLane();
        } catch (IllegalStateException error) {
            System.err.println(error.getMessage());
        }
    }
}

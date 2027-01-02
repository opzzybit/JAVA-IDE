import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MenstrualTrackerTest {

    private MenstrualTracker tracker;

    @BeforeEach
    public void setUp() {
        tracker = new MenstrualTracker(5, 28, 5);
    }

    @Test
    public void testThatMenstrualTracker_Exists() {
        assertNotNull(tracker);
    }

    @Test
    public void testThatCycleDateBelowOne_ThrowsException() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () ->
                new MenstrualTracker(0, 28, 5));
        System.err.println(error.getMessage());
        assertEquals("Cycle date must be between 1 and 31", error.getMessage());
    }

    @Test
    public void testThatCycleDateAboveThirtyOne_ThrowsException() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () ->
                new MenstrualTracker(32, 28, 5));
        System.err.println(error.getMessage());
        assertEquals("Cycle date must be between 1 and 31", error.getMessage());
    }

    @Test
    public void testThatCycleLengthBelowTwentyOne_ThrowsException() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () ->
                new MenstrualTracker(5, 20, 5));
        System.err.println(error.getMessage());
        assertEquals("Cycle length must be between 21 and 35 days", error.getMessage());
    }

    @Test
    public void testThatCycleLengthAboveThirtyFive_ThrowsException() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () ->
                new MenstrualTracker(5, 36, 5));
        System.err.println(error.getMessage());
        assertEquals("Cycle length must be between 21 and 35 days", error.getMessage());
    }

    @Test
    public void testThatPeriodDurationBelowTwo_ThrowsException() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () ->
                new MenstrualTracker(5, 28, 1));
        System.err.println(error.getMessage());
        assertEquals("Period duration must be between 2 and 8 days", error.getMessage());
    }

    @Test
    public void testThatPeriodDurationAboveEight_ThrowsException() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () ->
                new MenstrualTracker(5, 28, 9));
        System.err.println(error.getMessage());
        assertEquals("Period duration must be between 2 and 8 days", error.getMessage());
    }

    @Test
    public void testThatNextPeriodDate_IsCalculatedWhenItEntersNewMonth() {
        tracker = new MenstrualTracker(5, 28, 5);
        int nextPeriodDate = tracker.getNextPeriodDate();
        assertEquals(3, nextPeriodDate);
    }

    @Test
    public void testThatNextPeriodDate_IsCalculatedInSameMonth() {
        tracker = new MenstrualTracker(1, 28, 5);
        int nextPeriodDate = tracker.getNextPeriodDate();
        assertEquals(29, nextPeriodDate);
    }

    @Test
    public void testThatPeriodEndDate_IsCalculatedInSameMonth() {
        tracker = new MenstrualTracker(5, 28, 5);
        int periodEndDate = tracker.getPeriodEndDate();
        assertEquals(9, periodEndDate);
    }

    @Test
    public void testThatPeriodEndDate_IsCalculatedWhenItEntersNewMonth() {
        tracker = new MenstrualTracker(28, 28, 5);
        int periodEndDate = tracker.getPeriodEndDate();
        assertEquals(2, periodEndDate);
    }

    @Test
    public void testThatOvulationDayAndDate_AreCalculated() {
        tracker = new MenstrualTracker(5, 28, 5);
        int ovulationDay = tracker.getOvulationDay();
        int ovulationDate = tracker.getOvulationDate();

        assertEquals(14, ovulationDay);
        assertEquals(19, ovulationDate);
    }

    @Test
    public void testThatOvulationDate_IsCalculatedWhenItEntersNewMonth() {
        tracker = new MenstrualTracker(20, 28, 5);
        int ovulationDate = tracker.getOvulationDate();
        assertEquals(4, ovulationDate);
    }

    @Test
    public void testThatFertileWindowStartAndEnd_AreCalculated() {
        tracker = new MenstrualTracker(5, 28, 5);
        int fertileStart = tracker.getFertileWindowStart();
        int fertileEnd = tracker.getFertileWindowEnd();

        assertEquals(14, fertileStart);
        assertEquals(20, fertileEnd);
    }

    @Test
    public void testThatFertileWindowStart_IsCalculatedFromPreviousMonth() {
        tracker = new MenstrualTracker(18, 28, 5);
        int fertileStart = tracker.getFertileWindowStart();
        assertEquals(27, fertileStart);
    }

    @Test
    public void testThatCheckCyclePhase_ReturnsMenstrualFlowPeriod() {
        assertEquals("Menstrual Flow Period", tracker.checkCyclePhase(1));
        assertEquals("Menstrual Flow Period", tracker.checkCyclePhase(5));
    }

    @Test
    public void testThatCheckCyclePhase_ReturnsFertileWindowAndOvulationDay() {
        assertEquals("Fertile Window", tracker.checkCyclePhase(9));
        assertEquals("Ovulation Day", tracker.checkCyclePhase(14));
        assertEquals("Fertile Window", tracker.checkCyclePhase(15));
    }

    @Test
    public void testThatCheckCyclePhase_ReturnsSafePeriod() {
        assertEquals("Safe Period", tracker.checkCyclePhase(6));
        assertEquals("Safe Period", tracker.checkCyclePhase(20));
    }

    @Test
    public void testThatCheckCyclePhaseWithZeroDay_ThrowsException() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () ->
                tracker.checkCyclePhase(0));
        System.err.println(error.getMessage());
        assertEquals("Day must be within your cycle length", error.getMessage());
    }

    @Test
    public void testThatCheckCyclePhaseWithDayAboveCycleLength_ThrowsException() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () ->
                tracker.checkCyclePhase(29));
        System.err.println(error.getMessage());
        assertEquals("Day must be within your cycle length", error.getMessage());
    }
}

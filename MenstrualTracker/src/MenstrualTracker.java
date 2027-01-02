public class MenstrualTracker {
    private int cycleDate;
    private int cycleLength;
    private int periodDuration;

    public MenstrualTracker(int cycleDate, int cycleLength, int periodDuration) {
        if (cycleDate < 1 || cycleDate > 31) {
            throw new IllegalArgumentException("Cycle date must be between 1 and 31");
        }
        if (cycleLength < 21 || cycleLength > 35) {
            throw new IllegalArgumentException("Cycle length must be between 21 and 35 days");
        }
        if (periodDuration < 2 || periodDuration > 8) {
            throw new IllegalArgumentException("Period duration must be between 2 and 8 days");
        }
        this.cycleDate = cycleDate;
        this.cycleLength = cycleLength;
        this.periodDuration = periodDuration;
    }

    public int getCycleDate() {
        return cycleDate;
    }

    public int getCycleLength() {
        return cycleLength;
    }

    public int getPeriodDuration() {
        return periodDuration;
    }

    public int getNextPeriodDate() {
        int nextDate = cycleDate + cycleLength;
        if (nextDate > 30) {
            nextDate = nextDate - 30;
        }
        return nextDate;
    }

    public int getPeriodEndDate() {
        int endDate = cycleDate + periodDuration - 1;
        if (endDate > 30) {
            endDate = endDate - 30;
        }
        return endDate;
    }

    public int getOvulationDay() {
        return cycleLength - 14;
    }

    public int getOvulationDate() {
        int ovulationDate = cycleDate + getOvulationDay();
        if (ovulationDate > 30) {
            ovulationDate = ovulationDate - 30;
        }
        return ovulationDate;
    }

    public int getFertileWindowStart() {
        int startDate = getOvulationDate() - 5;
        if (startDate < 1) {
            startDate = startDate + 30;
        }
        return startDate;
    }

    public int getFertileWindowEnd() {
        int endDate = getOvulationDate() + 1;
        if (endDate > 30) {
            endDate = endDate - 30;
        }
        return endDate;
    }

    public String checkCyclePhase(int dayOfCycle) {
        if (dayOfCycle < 1 || dayOfCycle > cycleLength) {
            throw new IllegalArgumentException("Day must be within your cycle length");
        }
        if (dayOfCycle <= periodDuration) {
            return "Menstrual Flow Period";
        }
        int ovulationDay = getOvulationDay();
        if (dayOfCycle >= ovulationDay - 5 && dayOfCycle <= ovulationDay + 1) {
            if (dayOfCycle == ovulationDay) {
                return "Ovulation Day";
            }
            return "Fertile Window";
        }
        return "Safe Period";
    }
}

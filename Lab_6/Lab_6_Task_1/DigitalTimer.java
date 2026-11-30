public class DigitalTimer {
    private Counter hours;
    private Counter minutes;
    public DigitalTimer() {
        hours = new Counter(23);
        minutes = new Counter(59);
    }
    public DigitalTimer(int hours, int minutes) {
        this.hours = new Counter(23);
        this.minutes = new Counter(59);
        
        set(hours, minutes);
    }
    public void tick() {
        minutes.increment();
        
        if (minutes.getValue() == 0) {
            hours.increment();
        }
    }
    public void set(int hours, int minutes) {
        if (hours >= 0 && hours <= 23 && minutes >= 0 && minutes <= 59) {
            this.hours.set(hours);
            this.minutes.set(minutes);
        } else {
            System.out.println("Error: Invalid time input.");
        }
    }
    public String toString() {
        return hours.toString() + ":" + minutes.toString();
    }
}
public class Task1_JTime {
    public static void main(String[] args) {
        JTime t1 = new JTime(10, 30, 0); 
        JTime t2 = new JTime(12, 45, 30); 

        System.out.println("Time 1: " + t1);
        System.out.println("Time 2: " + t2);

        long diffSeconds = t1.secondsElapsed(t2);
        System.out.println("Elapsed seconds between t1 and t2: " + diffSeconds);

        JTime diffStamp = t1.timeElapsed(t2);
        System.out.println("Elapsed time as Time-stamp: " + diffStamp);

        int secondsAfterMidnight = 3600 + 1200;
        JTime t3 = new JTime(secondsAfterMidnight);
        System.out.println("Time constructed from " + secondsAfterMidnight + " seconds: " + t3);
    }
}

class JTime {
    private int hour;
    private int minute;
    private int second;

    public JTime() {
        this(0, 0, 0);
    }

    public JTime(int h, int m, int s) {
        this.hour = h;
        this.minute = m;
        this.second = s;
    }

    public JTime(int totalSeconds) {
        this.hour = totalSeconds / 3600;
        int remainder = totalSeconds % 3600;
        this.minute = remainder / 60;
        this.second = remainder % 60;
    }

    private int toSeconds() {
        return (hour * 3600) + (minute * 60) + second;
    }

    public long secondsElapsed(JTime other) {
        return Math.abs(this.toSeconds() - other.toSeconds());
    }

    public JTime timeElapsed(JTime other) {
        long diff = this.secondsElapsed(other);
        return new JTime((int)diff);
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d:%02d", hour, minute, second);
    }
}
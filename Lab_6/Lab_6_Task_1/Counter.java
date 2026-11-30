public class Counter {
    private int value;
    private int max;
    public Counter(int max) {
        this.max = max;
        this.value = 0;
    }
    public void set(int value) {
        if (value >= 0 && value <= max) {
            this.value = value;
        }
    }
    public void increment() {
        if (value < max) {
            value++;
        } else {
            value = 0; 
        }
    }
    public int getValue() {
        return value;
    }
    public String toString() {
        if (value < 10) {
            return "0" + value;
        } else {
            return "" + value;
        }
    }
}
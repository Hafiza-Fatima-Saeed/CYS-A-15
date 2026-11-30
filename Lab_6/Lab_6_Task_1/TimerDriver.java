public class TimerDriver {
    public static void main(String[] args) {
        DigitalTimer t1 = new DigitalTimer();
        System.out.println("Start: " + t1); 

        t1.tick();
        System.out.println("After tick: " + t1); 

        DigitalTimer t2 = new DigitalTimer(10, 58);
        System.out.println("Start T2: " + t2); 

        t2.tick(); 
        t2.tick(); 
        System.out.println("After wrapping minutes: " + t2); 

        DigitalTimer t3 = new DigitalTimer(23, 59);
        t3.tick();
        System.out.println("Midnight wrap: " + t3); 

        DigitalTimer t4 = new DigitalTimer();
        t4.set(25, 70); 
        System.out.println("After invalid set: " + t4);
    }
}
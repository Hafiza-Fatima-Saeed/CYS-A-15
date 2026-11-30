public class simulation {
    public static void main(String[] args) {
        DirectedWalker ali = new DirectedWalker();
        RandomWalker hasan = new RandomWalker();

        System.out.println("Starting: Ali's Location is = " + ali.getLocation() + "\tHassan's Location is = " + hasan.getLocation());
        System.out.println("Hasan has Random Movement, Ali follows order\n");

        for (int i = 1; i <= 3; i++) {
            
            ali.move();
            
            hasan.move();

            System.out.println("Ali is at = " + ali.getLocation());
            System.out.println("Hasan is at = " + hasan.getLocation());
            System.out.println(); 
        }
    }
}
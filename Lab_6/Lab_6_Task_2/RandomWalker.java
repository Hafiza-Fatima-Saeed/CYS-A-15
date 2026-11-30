import java.util.Random;
public class RandomWalker {
    private position pos; 
    private Random random;

    public RandomWalker() {
        pos = new position(); 
        random = new Random();
    }

    public String getLocation() {
        return pos.getLocation();
    }

    public void move() {
        int direction = random.nextInt(4);
        
        int nextX = pos.x;
        int nextY = pos.y;

        if (direction == 0) nextY++;      
        else if (direction == 1) nextY--;  
        else if (direction == 2) nextX++;  
        else if (direction == 3) nextX--;  

        if (nextX == 1 && nextY == 2) {
            System.out.println("Hasan encounters hurdle at [1:2]");
        } else {
            pos.x = nextX;
            pos.y = nextY;
        }
    }
}
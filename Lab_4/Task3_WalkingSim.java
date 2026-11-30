import java.util.Random;
import java.util.Scanner;

public class Task3_WalkingSim {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int aliX = 0, aliY = 0;
        int hasanX = 0, hasanY = 0;
        int obsX = 1, obsY = 2;

        System.out.println("Starting: Ali's Location is = (" + aliX + " : " + aliY + ")    " +
                           "Hassan's Location is = (" + hasanX + " : " + hasanY + ")  " +
                           "Hasan has Random Movement, Ali follows order");
        for (int i = 0; i < 3; i++) {
            System.out.println(); 
            System.out.print("ALi: Where should i go now: ");
            String aliMove = scanner.next();
            if (aliMove.equals("v")) { 
                aliY--;
            } else if (aliMove.equals("^")) {
                aliY++;
            } else if (aliMove.equals(">")) {
                aliX++;
            } else if (aliMove.equals("<")) { 
                aliX--;
            }
            
            System.out.println("Ali is at = (" + aliX + " : " + aliY + ")");
           
            int move = random.nextInt(4); 
            int tempX = hasanX;
            int tempY = hasanY;

            if (move == 0) tempY++;
            else if (move == 1) tempY--;
            else if (move == 2) tempX--;
            else if (move == 3) tempX++;

            if (tempX == obsX && tempY == obsY) {
                System.out.println("Hasan encounters hurdle at (" + obsX + ":" + obsY + ")");
            } else {
                hasanX = tempX;
                hasanY = tempY;
            }

            System.out.println("Hasan is at = (" + hasanX + " : " + hasanY + ")");
        }
        
        scanner.close();
    }
}
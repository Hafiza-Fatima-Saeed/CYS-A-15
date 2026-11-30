import java.util.Scanner;

public class DirectedWalker {
    private position pos;
    private Scanner scanner;

    public DirectedWalker() {
        pos = new position(); 
        scanner = new Scanner(System.in);
    }

    public String getLocation() {
        return pos.getLocation(); 
    }

    public void move() {
        System.out.print("ALi: Where should i go now: ");
        String direction = scanner.next().toLowerCase();

        if (direction.equals("v")) {
            pos.y--;
        } else if (direction.equals("^")) {
            pos.y++;
        } else if (direction.equals("<")) {
            pos.x--;
        } else if (direction.equals(">")) {
            pos.x++;
        } else {
            System.out.println("Invalid direction!");
        }
    }
}
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PacmanGame {
    GameBoard board = new GameBoard();
    Pacman pacman;
    List<Ghost> ghosts = new ArrayList<>();
    List<Food> foods = new ArrayList<>();
    String state = "RUNNING";   // RUNNING, WON or GAME OVER

    // Create Pacman, ghosts and food from the board layout.
    PacmanGame() {
        for (int r = 0; r < board.layout.length; r++) {
            for (int c = 0; c < board.layout[r].length(); c++) {
                char ch = board.layout[r].charAt(c);
                if (ch == 'P') pacman = new Pacman(r, c);
                if (ch == 'G') ghosts.add(new Ghost(r, c));
                if (ch == '.') foods.add(new Food(r, c));
            }
        }
    }

    void run() {
        Scanner scanner = new Scanner(System.in);

        while (state.equals("RUNNING")) {
            show();
            System.out.print("Move (W/A/S/D + Enter, Q to quit): ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.equals("Q")) {
                System.out.println("You quit. Final score: " + pacman.score);
                return;
            }

            if (input.equals("W")) pacman.move(-1, 0, board);
            else if (input.equals("S")) pacman.move(1, 0, board);
            else if (input.equals("A")) pacman.move(0, -1, board);
            else if (input.equals("D")) pacman.move(0, 1, board);
            else continue;   // invalid key, ask again

            eatFood();
            checkGhosts();
            if (state.equals("RUNNING")) {
                for (Ghost g : ghosts) g.move(board);
                checkGhosts();
            }
            checkWin();
        }

        show();
        if (state.equals("WON")) System.out.println("You ate all the food. You win!");
        else System.out.println("A ghost caught you. Game over!");
    }

    // Eat food on Pacman's square.
    void eatFood() {
        for (Food f : foods) {
            if (!f.eaten && f.row == pacman.row && f.col == pacman.col) {
                f.eaten = true;
                pacman.score += 10;
            }
        }
    }

    // A ghost on Pacman's square ends the game.
    void checkGhosts() {
        for (Ghost g : ghosts) {
            if (g.row == pacman.row && g.col == pacman.col) {
                state = "GAME OVER";
            }
        }
    }

    // All food eaten means the player wins.
    void checkWin() {
        if (!state.equals("RUNNING")) return;
        for (Food f : foods) {
            if (!f.eaten) return;
        }
        state = "WON";
    }

    // Clear the screen and show the board, score and state.
    void show() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
        board.draw(pacman, ghosts, foods);
        System.out.println("Score: " + pacman.score + "   State: " + state);
    }

    public static void main(String[] args) {
        new PacmanGame().run();
    }
}

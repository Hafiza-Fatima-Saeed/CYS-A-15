import java.util.Random;

public class Ghost {
    int row;
    int col;
    Random random = new Random();

    Ghost(int row, int col) {
        this.row = row;
        this.col = col;
    }

    // Pick a random direction and move if there is no wall.
    void move(GameBoard board) {
        int newRow = row;
        int newCol = col;
        int dir = random.nextInt(4);

        if (dir == 0) newRow--;        // up
        else if (dir == 1) newRow++;   // down
        else if (dir == 2) newCol--;   // left
        else newCol++;                 // right

        if (!board.isWall(newRow, newCol)) {
            row = newRow;
            col = newCol;
        }
    }
}

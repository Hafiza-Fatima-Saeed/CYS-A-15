public class Pacman {
    int row;
    int col;
    int score = 0;

    Pacman(int row, int col) {
        this.row = row;
        this.col = col;
    }

    // Move one step unless there is a wall.
    void move(int dRow, int dCol, GameBoard board) {
        if (!board.isWall(row + dRow, col + dCol)) {
            row = row + dRow;
            col = col + dCol;
        }
    }
}

import java.util.List;

public class GameBoard {
    // # = wall, . = food, P = Pacman start, G = Ghost start
    String[] layout = {
        "###################",
        "#G.......#.......G#",
        "#.##.###.#.###.##.#",
        "#.................#",
        "#.##.#.#####.#.##.#",
        "#....#.......#....#",
        "#.##.#.#####.#.##.#",
        "#........P........#",
        "#.##.###.#.###.##.#",
        "#.................#",
        "###################"
    };

    boolean isWall(int row, int col) {
        return layout[row].charAt(col) == '#';
    }

    // Draw the board with walls, food, ghosts and Pacman.
    void draw(Pacman pacman, List<Ghost> ghosts, List<Food> foods) {
        for (int r = 0; r < layout.length; r++) {
            String line = "";
            for (int c = 0; c < layout[r].length(); c++) {
                char ch = ' ';
                if (isWall(r, c)) ch = '#';
                for (Food f : foods) {
                    if (!f.eaten && f.row == r && f.col == c) ch = '.';
                }
                for (Ghost g : ghosts) {
                    if (g.row == r && g.col == c) ch = 'G';
                }
                if (pacman.row == r && pacman.col == c) ch = 'P';
                line = line + ch;
            }
            System.out.println(line);
        }
    }
}

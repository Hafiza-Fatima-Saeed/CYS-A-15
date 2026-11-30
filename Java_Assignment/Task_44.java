public class Task_44 {
    static int solutionCount = 0;
    static int[] board = new int[6]; 
    static boolean boardPrinted = false;
    public static void main(String[] args) {
        solve(0);
        System.out.println("Total solutions for N=6: " + solutionCount);
    }
    static void solve(int row) {
        if (row == 6) {
            solutionCount++;
            if (!boardPrinted) {
                printBoard();
                boardPrinted = true;
            }
            return;
        }
        for (int col = 0; col < 6; col++) {
            if (isSafe(row, col)) {
                board[row] = col;
                solve(row + 1);
            }
        }
    }
    static boolean isSafe(int row, int col) {
        for (int i = 0; i < row; i++) {
            
            if (board[i] == col || Math.abs(board[i] - col) == Math.abs(i - row)) {
                return false;
            }
        }
        return true;
    }
    static void printBoard() {
        System.out.println("One valid board:");
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print(board[i] == j ? "Q " : ". ");
            }
            System.out.println();
        }
        System.out.println();
    }
}

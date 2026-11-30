import java.util.Arrays;
public class Task_31 {
    public static void main(String[] args) {
        System.out.println("--- Pascal's Triangle ---");
        printPascalTriangle(5);
    }
    public static void printPascalTriangle(int n) {
        int[][] triangle = new int[n][];

        for (int i = 0; i < n; i++) {
           
            triangle[i] = new int[i + 1];
            triangle[i][0] = 1; // First element is always 1
            triangle[i][i] = 1; // Last element is always 1

            
            for (int j = 1; j < i; j++) {
                triangle[i][j] = triangle[i - 1][j - 1] + triangle[i - 1][j];
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(triangle[i][j] + " ");
            }
            System.out.println();
        }
    }

}

import java.util.Scanner;

public class Task_22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matrix= new int[3][3];
        int[][] transpose= new int[3][3];
        System.out.println("Enter numbers:");
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                transpose[j][i]=matrix[i][j];
            }
        }
        System.out.println("Transpose Matrix:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
        boolean isSymmetric = true;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (matrix[i][j] != transpose[i][j]) {
                    isSymmetric = false;
                    break;
                }
            }
        }
        if (isSymmetric) {
            System.out.println("The matrix is Symmetric.");
        } else {
            System.out.println("The matrix is NOT Symmetric.");
        }
        
        sc.close();
    }
}

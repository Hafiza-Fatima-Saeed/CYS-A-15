import java.util.Scanner;
public class Task_11 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter Numbers:");
        int n = sc.nextInt();
        int a = 0;
        int b = 1;
        System.out.print("First " + n + " Fibonacci Sequence: ");
        for(int i =0; i<n; i++){
            System.out.print(a + " ");
            int x = a + b;
            a = b;
            b = x;
        }
        sc.close();
    }
}

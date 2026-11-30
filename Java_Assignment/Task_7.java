import java.util.Scanner;
public class Task_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Numbers:");
        int nums = sc.nextInt();
        while (nums >= 10){
            int sum = 0;
            while (nums > 0){
                sum = sum + (nums % 10);
                nums = nums / 10;
            }
            System.out.println("Sum: " + sum);
            nums = sum;
        }
        System.out.println("Final Digit: " + nums);
        sc.close();
    }
}

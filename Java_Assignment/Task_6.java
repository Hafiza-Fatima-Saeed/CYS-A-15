import java.util.Scanner;
public class Task_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Digits:");
        int nums = sc.nextInt();
        if (nums < 0){
            nums = -nums;
        }
        
        if (nums == 0){
            System.out.println("0");
        }else {
            while (nums > 0){
                int digit = nums % 10;
                System.out.println(digit);
                nums = nums / 10;
            }
            System.out.println();
        }
        sc.close();
    }
}

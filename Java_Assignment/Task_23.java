import java.util.Scanner;

public class Task_23 {
    public static String toBinaryLoop(int n){
        if(n == 0) return "0";
        String binary = "";
        while(n>0){
            int remainder = n%2;
            binary = remainder + binary;
            n = n/2;
        }
        return binary;
    }
    public static String toBinaryRecursion(int n){
        if(n == 0){
            return "";
        }
        return toBinaryRecursion(n/2) + (n%2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter decimal number:");
        int num = sc.nextInt();

        if (num == 0) {
            System.out.println("Binary (Loop): 0");
            System.out.println("Binary (Recursive): 0");
        } else {
            System.out.println("Binary (Loop): " + toBinaryLoop(num));
            System.out.println("Binary (Recursive): " + toBinaryRecursion(num));
        }
        
        sc.close();
    }
}

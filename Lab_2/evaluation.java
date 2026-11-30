import java.util.Scanner;
public class evaluation{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Minutes:");
        int m = sc.nextInt();
        
        int a = (m /60) % 24;
        int b = m % 60;
        System.out.println("New Time is:" + a + ":" + b);
        
    }
}
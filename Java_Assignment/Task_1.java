import java.util.Scanner;
public class Task_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        
        int check = 0;
        while(check < num){
            check = check + 2;
        }

        if (check == num){
            System.out.println("Number is Even.");
        }else{
            System.out.println("Number is Odd.");
        }
        sc.close();
    }
}

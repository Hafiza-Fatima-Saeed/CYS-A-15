import java.util.Scanner;
public class array {
    public static void main(String[] args){
        
        int[] arr = {2,4,5,3,6,32,78,60,54,9,8,12};
        Scanner a = new Scanner(System.in);
        System.out.println("Enter Start Number:");
        int start = a.nextInt();
        System.out.println("Enter End Number:");
        int end = a.nextInt();
        System.out.println("Enter Number:");
        int I = a.nextInt();
        for (int i=start; i<end; i+=I) {
            System.out.println(arr[i]);
        }
    }
}

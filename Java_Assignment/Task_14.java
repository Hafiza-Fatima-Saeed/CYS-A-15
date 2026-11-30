import java.util.Scanner;

public class Task_14 {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter Numbers:");
        int[] arr= new int[10];
        for(int i =0; i<10; i++){
            arr[i]= sc.nextInt();
        }
        int largest = Integer.MIN_VALUE;
        int second_largest = Integer.MIN_VALUE;
        for(int i=0;i < 10; i++){
            if(arr[i]>largest){
                second_largest = largest;
                largest = arr[i];
            }else if(arr[i]>second_largest && arr[i]!=largest){
                second_largest = arr[i];
            }
        }
        if(second_largest==Integer.MIN_VALUE){
            System.out.println("There is no second largest value. All elements are equal.");
        }else{
            System.out.println("Second Largest Value: " + second_largest);
        }
    }
}

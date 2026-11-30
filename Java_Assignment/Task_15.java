import java.util.Scanner;

public class Task_15 {
    public static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
    public static void rotateLeft(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
        
        if (k == 0) return; 
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
        reverse(arr, 0, n - 1);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter k (positions to rotate left): ");
        int k = sc.nextInt();
        rotateLeft(arr, k);
        System.out.println("Array after rotating left by " + k + " positions:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        
        sc.close();
    }
}

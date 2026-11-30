import java.util.Arrays;

public class Task_42 {
    public static void main(String[] args) {
        System.out.println("Merge Two Sorted Arrays");
        int[] arr1 = {1, 3, 5, 7};
        int[] arr2 = {2, 4, 6, 8};
        int[] merged = mergeSortedArrays(arr1, arr2);
        System.out.println(Arrays.toString(merged));
    
    }
    public static int[] mergeSortedArrays(int[] arr1, int[] arr2) {
        int n = arr1.length;
        int m = arr2.length;
        int[] merged = new int[n + m];

        int i = 0, j = 0, k = 0;
        while (i < n && j < m) {
            if (arr1[i] <= arr2[j]) {
                merged[k] = arr1[i];
                i++;
            } else {
                merged[k] = arr2[j];
                j++;
            }
            k++;
        }

        while (i < n) {
            merged[k] = arr1[i];
            i++;
            k++;
        }
        while (j < m) {
            merged[k] = arr2[j];
            j++;
            k++;
        }

        return merged;
    }

}

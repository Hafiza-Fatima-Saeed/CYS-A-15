public class Task19 {
    public static void main(String[] args) {
        int[] input = {4, 5, 9, 4, 9, 6, 7, 5, 9, 10};
        
        System.out.print("Original Array: ");
        printArray(input);
        
        removeDuplicates(input);
    }

    public static void removeDuplicates(int[] arr) {
        int[] temp = new int[arr.length];
        int j = 0; 
        
        for (int i = 0; i < arr.length; i++) {
            boolean isDuplicate = false;
            
            for (int k = 0; k < j; k++) {
                if (arr[i] == temp[k]) {
                    isDuplicate = true;
                    break;
                }
            }
            
            if (!isDuplicate) {
                temp[j] = arr[i];
                j++;
            }
        }
        
        int[] result = new int[j];
        for (int i = 0; i < j; i++) {
            result[i] = temp[i];
        }
        
        System.out.print("Array after removing duplicates: ");
        printArray(result);
    }

    public static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
public class Task_35 {
    public static void main(String[] args) {
        System.out.println("Binary Search");
        int[] sortedArr = {1, 3, 5, 7, 9, 11};
        System.out.println("Found 7 at index: " + binarySearchWithSteps(sortedArr, 7));
        
        int[] dupArr = {1, 2, 2, 2, 3, 4, 5};
        System.out.println("First occurrence of 2 at index: " + firstOccurrence(dupArr, 2));
    }
    public static String binarySearchWithSteps(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        int steps = 0;

        while (left <= right) {
            steps++;
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return "Index " + mid + " (Steps: " + steps + ")";
            }
            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return "Not found (Steps: " + steps + ")";
    }

    public static int firstOccurrence(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                result = mid;      
                right = mid - 1;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return result;
    }
}

public class Task_30 {
    public static int MissingNumber(int[] nums, int n){
        int expectedsum = n*(n+1)/2;
        int actualsum = 0;
        for(int num:nums){
            actualsum = actualsum + num;
        }
        return expectedsum - actualsum;
    }
    public static void main(String[] args) {
        int n = 12;
        int[] nums = {1,2,3,4,6,7,8,9,10,11,12};
        System.out.println("Missing Number: " + MissingNumber(nums, n));
    }
}

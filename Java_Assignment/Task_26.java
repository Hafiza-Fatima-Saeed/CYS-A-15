public class Task_26 {
    public static void main(String[] args) {
        System.out.println("Armstrong Numbers between 1 and 1000 are: ");
        for(int i =1; i<=1000; i++){
            int originalNum = i;
            int sum = 0;
            int temp = i;
            while(temp > 0){
                int digit = temp % 10;
                sum = sum + (digit*digit*digit);
                temp = temp / 10;
            }
            if(sum == originalNum){
                System.out.print(originalNum + " ");
            }
        }
    }
}

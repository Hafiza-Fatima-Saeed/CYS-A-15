public class Task_21 {
    static int count = 0;
    public static long power(int x, int n){
        if(n == 0) return 1;
        long temp = power(x, n/2);
        if(n%2==0){
            count++;
            return temp*temp;
        }else{
            count = count +2;
            return x*temp*temp;
        }
    }
    public static void main(String[] args) {
        int x = 2;
        int n = 30;
        long result = power(x, n);
        System.out.println(x+" ^ "+n+" = " + result);
        System.out.println("Multiplication Count: " +count);
    }

}

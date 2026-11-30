public class Task_50 {
    public static void main(String[] args) {
        int n = 50;
        int[] result = new int[200]; 
        result[0] = 1;
        int size = 1;

        
        for (int x = 2; x <= n; x++) {
            int carry = 0;
            for (int i = 0; i < size; i++) {
                int prod = result[i] * x + carry;
                result[i] = prod % 10; // Store last digit
                carry = prod / 10;     // Carry over the rest
            }

            
            while (carry != 0) {
                result[size] = carry % 10;
                carry = carry / 10;
                size++;
            }
        }

        
        System.out.print("50! = ");
        for (int i = size - 1; i >= 0; i--) {
            System.out.print(result[i]);
        }
        System.out.println();
    }
}


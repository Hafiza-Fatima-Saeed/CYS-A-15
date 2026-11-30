public class Task_33 {
    public static void main(String[] args){
         System.out.println("String Permutations: ");
         generatePermutations("ABC", "");
    }
    public static void generatePermutations(String str, String prefix) {
        if (str.length() == 0) {
            System.out.println(prefix);
            return;
        }

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            String remaining = str.substring(0, i) + str.substring(i + 1);
            generatePermutations(remaining, prefix + ch);
        }
    }
}

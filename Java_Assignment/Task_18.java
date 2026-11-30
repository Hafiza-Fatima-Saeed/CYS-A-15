import java.util.Scanner;
public class Task_18 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter first string:");
        String st1 = sc.nextLine();
        System.out.println("Enter second string:");
        String st2 = sc.nextLine();
        if(areAnagrams(st1,st2)){
            System.out.println(st1 + " and " + st2 +" are anagrams.");
        }else {
            System.out.println(st1 + " and " + st2 +" are not anagrams.");
        }
        sc.close();
    }
    public static boolean areAnagrams(String s1, String s2){
        if(s1.length() != s2.length()){
            return false;
        }
        int[] count = new int[26];
        for(int i =0; i<s1.length(); i++){
            count[s1.charAt(i) - 'a']++;
            count[s2.charAt(i) - 'a']--;
        }
        for(int i =0; i<s1.length(); i++){
            if (count[i]!=0){
                return false;
            }
        }
        return true;
    }
}

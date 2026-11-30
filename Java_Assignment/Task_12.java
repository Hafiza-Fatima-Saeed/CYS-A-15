import java.util.Scanner;
public class Task_12 {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter String:");
        String sen = sc.nextLine();
        String cleaned = "";
        for(int i=0; i<sen.length(); i++){
            char ch = sen.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                cleaned = cleaned + Character.toLowerCase(ch);
            }
        }
        String reversed = "";
        for (int i = cleaned.length()-1; i>=0; i--){
            reversed = reversed + cleaned.charAt(i);
        }
        if(cleaned.equals(reversed)){
            System.out.println("It is palindromic.");
        }else {
            System.out.println("It is not palindromic.");
        }
    }
     
}

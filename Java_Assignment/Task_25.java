import java.util.Scanner;

public class Task_25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String:");
        String sen = sc.nextLine();
        int[] count= new int[256];
        for(int i=0; i<sen.length(); i++){
            count[sen.charAt(i)]++;
        }
        char result = ' ';
        boolean found = false;
        for(int i=0; i<sen.length(); i++){
            if(count[sen.charAt(i)]==1){
                result = sen.charAt(i);
                found = true;
                break;
            }
        }
        if(found){
            System.out.println("First non-repeating character: " + result);
        }else{
            System.out.println("None");
        }
        sc.close();
    }
}

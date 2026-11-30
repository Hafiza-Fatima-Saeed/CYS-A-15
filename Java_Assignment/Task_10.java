import java.util.Scanner;
public class Task_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String:");
        String sen = sc.nextLine();
        int vowels = 0, consonants = 0, digits = 0, others = 0;
        for(int i =0; i<sen.length(); i++){
            char ch = Character.toLowerCase(sen.charAt(i));
            if(ch >= 'a' && ch <= 'z'){
                if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                    vowels++;
                }else{
                    consonants++;
                }
                } else if(ch>='0' && ch<='9'){
                    digits++;
                }else{
                    others++;
                }
            }
            System.out.println("Vowels: " + vowels);
            System.out.println("Consonants: " + consonants);
            System.out.println("Digitss: " + digits);
            System.out.println("Other Characters: " + others);
            sc.close();
        }
}


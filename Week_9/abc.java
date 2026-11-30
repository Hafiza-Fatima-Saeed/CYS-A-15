import java.io.File;
import java.util.Scanner;
import java.io.IOException;
class abc{
    public static void main(String[] args)throws IOException{
        File f = new File("Students.xls");
        Scanner sc = new Scanner(f);
        while(sc.hasNextLine()){
            System.out.println(sc.nextLine());
        }
    }
}

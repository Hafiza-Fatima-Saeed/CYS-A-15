import java.io.IOException;
import java.io.FileWriter;
import java.util.Scanner;
public class main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        FileWriter fw = new FileWriter("Students.xls");
        fw.write("Student Name\tStudent RollNumber\tObtained Marks\tTotal Marks\tPercentage\tGrade\tStatus\n");
        System.out.println("Enter number of students:");
        int num = sc.nextInt();
        sc.nextLine();
        for (int i=1; i <= num; i++){
            System.out.println("Enter student name:");
            String name = sc.nextLine();
            sc.nextLine();
            System.out.println("Enter student roll number:");
            String roll = sc.nextLine();
            System.out.println("Enter obtained marks:");
            double ob = sc.nextDouble();
            sc.nextLine();
            System.out.println("Enter total marks:");
            double total = sc.nextDouble();
            double per = (ob * 100) / total;
            System.out.println("Percentage:" + per);
            char grade =' ';
            if (per > 85){
                grade = 'A';
                System.out.println(grade);
            }else if(per > 75){
                grade = 'B';
                System.out.println(grade);
            }else if(per > 60){
                grade = 'C';
                System.out.println(grade);
            }else{
                grade = 'D';
                System.out.println(grade);
            }
            sc.nextLine();
            String st = "";
            if (per> 50){
                st = "Passed";
                System.out.println(st);
            }else{
                st = "Failed";
                System.out.println(st);
            }
            fw.write(name+"\t"+roll+"\t"+ob+"\t"+total+"\t"+per+"\t"+grade+"\t"+st+"\n");
        }
        fw.close();
    }
}

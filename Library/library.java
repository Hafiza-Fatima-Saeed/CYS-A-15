import java.util.Scanner;
public class library {
    String title;
    int shelfnumber;
    public library(String title, int shelfnumber) {
        this.title = title;
        this.shelfnumber = shelfnumber;
    }
    void display(){
        System.out.println("Title: "+ title);
        System.out.println("Shelf Number: "+ shelfnumber);
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter number of books:");
        int n = sc.nextInt();
        sc.nextLine();
        if(n <= 0){
            System.out.println("Number of books must be greater than 0.");
            return ;
        }
        library[] books = new library[n];
        for(int i=0; i<n; i++){
            System.out.println("Enter details for book" +(i+1)+":");
            System.out.println("Enter book title:");
            String title= sc.nextLine();
            System.out.println("Enter shelf number:");
            int shelfnumber= sc.nextInt();
            sc.nextLine();
            if(shelfnumber <= 0){
            System.out.println("Invalid shelf number!");
            shelfnumber = 1;
        }
        books[i] = new library(title, shelfnumber);
        }
        System.out.println("Library Data");
        for(int i=0; i<n; i++){
            books[i].display();
        }
    }
} 

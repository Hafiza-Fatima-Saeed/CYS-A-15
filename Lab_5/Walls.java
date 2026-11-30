import java.util.Scanner;

public class Walls {
    private String flavour;
    private int numberofscoops;
    private String conetype;
    private int price;

    public Walls() {
        this.flavour = "Vanilla";
        this.numberofscoops = 1;
        this.conetype = "Sugar";
        calculatePrice();
    }

    public Walls(String flavour, int numberofscoops, String conetype) {
        this.flavour = flavour;
        this.numberofscoops = numberofscoops;
        this.conetype = conetype;
        calculatePrice();
    }

    private void calculatePrice(){
        this.price = this.numberofscoops * 75;
        if(this.conetype == "waffle"){
            this.price = this.price + 40;
        }
    }

    public void displayOrder(){
        System.out.println("-----------Your Order-------------");
        System.out.println("Flavour: "+flavour);
        System.out.println("Number of Scoops: "+numberofscoops);
        System.out.println("Cone Type: "+conetype);
        System.out.println("Total Price: Rs. "+price);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String chosenflavour = "";
        int chosenscoops = 0 ;
        String chosencone = "";
        
        System.out.println("Welcome to Walls Ice Cream!");
        System.out.println("\nChoose a Flavor:");
        System.out.println("1. Chocolate");
        System.out.println("2. Vanilla");
        System.out.println("3. Strawberry");
        System.out.println("4. Mango");
        System.out.println("5. Tutti Fruit");
        System.out.println("6. Almond Crunch");
        System.out.println("7. Coffee");
        System.out.print("Enter number (1-7): ");
        int flavournum = sc.nextInt();
        switch(flavournum){
            case 1: chosenflavour = "Chocolate"; break;
            case 2: chosenflavour = "Vanilla"; break;
            case 3: chosenflavour = "Strawberry"; break;
            case 4: chosenflavour = "Mango"; break;
            case 5: chosenflavour = "Tutti Fruit"; break;
            case 6: chosenflavour = "Almond Crunch"; break;
            case 7: chosenflavour = "Coffee"; break;
            default:
                System.out.println("Invalid Number! Defaulting to Vanilla.");
                chosenflavour = "Vanilla";
        }

        System.out.print("\nHow many scoops? (Enter a number): ");
        int scoopchoice = sc.nextInt();
        chosenscoops = scoopchoice;
        
        System.out.println("Choose Cone:");
        System.out.println("1. Sugar");
        System.out.println("2. Waffle");
        System.out.println("Enter 1 or 2: ");
        int conechoice = sc.nextInt();
        switch(conechoice){
            case 1: chosencone = "Sugar"; break;
            case 2: chosencone = "Waffle"; break;
            default:
                System.out.println("Invalid Number!");
                chosencone = "Sugar";
        }

        Walls order1 = new Walls(chosenflavour, chosenscoops, chosencone);
        order1.displayOrder();
    }
}

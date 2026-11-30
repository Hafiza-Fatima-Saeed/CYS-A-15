public class customer {
    int id;
    String name;

    public customer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display(){
        System.out.println("Customer's ID: "+ id + " Customer's Name: " + name );
    }

}

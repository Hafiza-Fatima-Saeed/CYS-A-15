public class product {
    int id;
    String name;
    double price;
    int quantity;

    public product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    
    double getTotal(){
        return price * quantity;
    }

    void Display() {
        System.out.println(id + "  " + name + " Price: " + price + " Qty: " + quantity + " Total: " + getTotal());
    }
}

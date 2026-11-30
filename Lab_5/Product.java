public class Product {
    private String name;
    private int price;
    private int quatity;
    private static int totalProduct = 0;

    public Product() {
        this.name = "Unknown";
        this.price = 0;
        this.quantity = 0;
        counter();
    }

    public Product(String name, int price, int quatity) {
        this.name = name;
        this.price = price;
        this.quatity = quatity;
        counter();
    }

    public void getData(){
        System.out.println("Product: "+ name);
        System.out.println("Price: "+ price);
        System.out.println("Quantity: "+ quatity);
    }

    public static void counter(){
        totalProduct++;
    }

    public static int countProduct(){
        return totalProduct;
    }

    public static void main(String[] args) {
        Product p1 = new Product("Snacks", 1000, 25);
        Product p2 = new Product("Chocolate", 500, 2);
        Product p3 = new Product("Eyeliner", 300, 1);
        Product p4 = new Product("Laptop", 50000, 1);
        Product p5 = new Product("Chairs", 10000, 4);
        
        p4.getData();
        p2.getData();

        int total = Product.countProduct();
        System.out.println("Total Product Created: "+ total);
    }
}

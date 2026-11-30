public class Test {
    public static void main(String[] args) {
        teacher t1 = new teacher("Ayfa");
        department d1 = new department("CE", t1);
        d1.info();
        house h = new house();
        h.display(); 
    }
}

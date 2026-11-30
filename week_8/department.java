public class department {
    String name;
    teacher t;

    public department(String name, teacher t) {
        this.name = name;
        this.t = t;
    }
    void info(){
        System.out.println(name+" department has "+ t.name +" as a teacher.");
    }
     
}

class encapsulation {
    private String name;
    private int age;
    String CNIC;

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        this.age = age;
    }
}

public class main{
    public static void main(String[] args){
        encapsulation e1= new encapsulation();
        e1.CNIC = "3520233075730";
        e1.setName("Fatima");
        e1.setAge(19);
        System.out.println(e1.getName());
        System.out.println(e1.getAge());
        System.out.println(e1.CNIC);
    }
}
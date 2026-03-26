package OOPpackage.Encapsulation;


class Animal{
    private int id;
    private String name;
    private int age;
    private String location;


    public Animal(int id, String name,int age, String location){
        this.id = id;
        this.name = name;
        this.age = age;
        this.location = location;

    }

    public void setId(int id){
        this.id =  id;
    }

    public int getId(){
        return id;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setAge(int age){
        this.age = age;
    }

    public int getAge(){
        return age;
    }

    public void setLocation(String location){
        this.location = location;
    }

    public String getLocation(){
        return location;
    }
}
public class EncapsulationDemo2 {

    public static void main(String[] args) {
        Animal a1 = new Animal(1,"pig", 10,"france");
        Animal a2 = new Animal(2,"Dog", 4,"US");
        a1.setName("hen");

        System.out.println(a1.getName());
        System.out.println(a2);
    }
}

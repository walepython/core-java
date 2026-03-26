package OOPpackage.Encapsulation;

/*
fundamentals of OOP

1. Encapsulation
2. Inheritance
3. Polymorphism
4. Abstraction
*/

// Encapsulation (data binding)--> setter and getter or accessor and mutator

class Erudite{
    private String name;
    private int age;

    public void setName(String my_name){
        this.name = my_name;


    }
    public String getName(){
         return this.name;

    }

    public void setAge(int age){
        this.age = age;

    }
    public int getAge(){
        return age;

    }

}
public class EncapsulationDemo1 {

    public static void main(String[] args) {

        Erudite e1 = new Erudite();
        Erudite e2 = new Erudite();
        Erudite e3 = new Erudite();


        // e1.name = " john";
        // e1.age = 21;
     //  all this can not work due to the private key word that we use to declear the variable name in the class
        // e2.name = " jack";
        // e2.age = 24;
        //System.out.println(e1.name);


        e1.setName("alexander");
        System.out.println(e1.getName());

        e1.setName("john");
        e2.setName("alex");

        // System.out.println(e2.getName());
    }
}

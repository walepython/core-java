package OOPpackage.objectdemopackage;

public class ObjectOrientedDemo4 {

    String name;
    int age;
    int level;

    public ObjectOrientedDemo4(){
        System.out.println("helloo non param constructor");
    }

    public ObjectOrientedDemo4(String myName, int age){
        this.name = myName;
        this.age = age;
    }

    public ObjectOrientedDemo4(String myName, int age, int level){
        this.name = myName;
        this.age = age;
        this.level = level;

    }

    public void show(){
        System.out.println("my name is " + this.name.toUpperCase() + " I am " + this.age);
    }

    public void show1(){
        System.out.println("my name is " + this.name + " I am " + this.age + "  I am in "+ this.level + " level");
    }



}

package OOPpackage.objectdemopackage;

// constructor is a special method in a class which can help us to create the object of the class.
// Note: a default constructor we be given to you whether you create or not.
// Note: immediately you create an object of a class, the constructor we be call automatically

public class ObjectOrientedDemo2 {

    int x; // instance or non-static variable or attribute or field or property
    static int y = 25; // class variable or static variable

    // default constructor
    public ObjectOrientedDemo2(){
        System.out.println("this is the constructor");
    }


    public ObjectOrientedDemo2(int x){
        System.out.println("this is a parameterized constructor with int");
    }

    public ObjectOrientedDemo2(String name){
        System.out.println("this is a parametrized constructor with string prama");
    }


    public ObjectOrientedDemo2(int x, int y){
        System.out.println("this is a constructor with two parameters");
    }

    public void test(){
        System.out.println("this is a method in ObjectOrienteddemo2 class");
    }

    public void test1(){
        System.out.println("this is a test1 method");
    }

    public void test2(){
        System.out.println("this is a test2 method");
    }
}

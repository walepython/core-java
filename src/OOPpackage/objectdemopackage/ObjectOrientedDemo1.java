package OOPpackage.objectdemopackage;



// OOP(Object Oriented Programming)
// classes and objects

// inside a class we can have:
//  properties, methods and constructors

class RealJava{
    int x; // instance or non-static variable or attribute or field or property
    static int y = 25; // class variable or static variable

    // this is a non-static or instance method which means we need to create the object
    // of the class before we can call it.

    public void method1() {
        System.out.println("this is a non-static method1 in RealJava class");
    }

    // this is a static method or class method which means we dont need to create the object
    // of the class before we can call it because it belongs to the class
    public static int method2(){
        //System.out.println("this is a non-static method2 in RealJava class");
        return 6;
    }
}
public class ObjectOrientedDemo1 {


    public static void main(String[] args) {
        //System.out.println(RealJava.method2());
        RealJava obj1 = new RealJava();
        obj1.method1();

        ObjectOrientedDemo2 obj = new ObjectOrientedDemo2();
        ObjectOrientedDemo2 obj4 = new ObjectOrientedDemo2(5);
        ObjectOrientedDemo2 obj2 = new ObjectOrientedDemo2("helloo");
        ObjectOrientedDemo2 obj3 = new ObjectOrientedDemo2("3,5");

         obj3.test();
        //ObjectOrientedDemo2.test();


    }
}

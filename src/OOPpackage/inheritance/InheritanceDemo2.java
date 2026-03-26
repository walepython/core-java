package OOPpackage.inheritance;

// Access and non Access modifiers:
/*
 Access modifiers:
 1. for class, we have default public
 2. for methods, attributes and constructors, we have public, default, private, protected

 Non Access modifiers:
 1. for class (abstract, final): when you use abstract keyword with a class, that means
 you can not create the object of the class, to create the object of the class, we must create
 a class that wll inherit it. Also, when we use final keyword with a class, that means we
 cannot inherit the class

 2. for methods and variables(final, abstract, static): when we use final keyword with a method
 that means we cannot override the method. when we use abstract keyword with a method,
 that means we cannot define the body of the method, to define the body of the method,
 we need to create subclass that we inherit that class where abstract method exist.

 when we use final keyword with a variable, that mean you cannot change the value of the
 variable, that is, it has become a constant.

 when we use final keyword with a class, then that means we cannot inherit the class.

 OOP concepts: encapsulation, polymorphism, abstraction, inheritance
*/


// Inheritance
// 5 type of inheritance ( single level, multilevel, multiple, hierarchical and hybrid)

// Note: the subject of a subclass (child class) is also an object of a superclass (parent class).

// super class or parent class or base class


class Transpotation{

    public void addMethod(int x, int y){
        System.out.println(x+y);
    }

    public void subMethod(int x, int y){
        System.out.println(x-y);
    }
}

// modification(importance of inheritance)

// single level inheritance

class Hero extends Transpotation{

    public void productMethod(int x, int y){
        System.out.println(x*y);
    }
}


public class InheritanceDemo2 {

    public static void main(String[] args) {

       // Transpotation t = new Transpotation();
       // t.addMethod(4,6);

        Hero h = new Hero();

        //h.productMethod();
    }
}

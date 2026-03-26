package OOPpackage.inheritance;


// Inheritance
// 5 type of inheritance ( single level, multilevel, multiple, hierarchical and hybrid)

// Note: the object of a subclass (child class) is also an object of a superclass (parent class).

// super class or parent class or base class
class FirstComputer{
    //static int x = 5;

    static int add(int x, int y){
        return x + y;
    }

    static int sub(int x, int y){
        return x - y;
    }
}

// Before Inheritance

/*class SecondComputer{
    static int add(int x, int y){
        return x + y;
    }

    static int sub(int x, int y){
        return x - y;
    }

    static int mul(int x, int y){
        return x * y;
    }

    static double div(double x, int y){
        return x / y;
    }
}*/

// subclass or child class or derived class
// single level inheritance(one parent and one child class )

class SecondComputer extends FirstComputer{


    static int mul(int x, int y){
        return x * y;
    }

    static double div(double x, int y){
        return x / y;
    }
}
public class InheritanceDemo1 {
    public static void main(String[] args) {
        System.out.println(SecondComputer.add(3,9));

        System.out.println(FirstComputer.add(4,6));
        System.out.println(SecondComputer.sub(9,3));
    }
}

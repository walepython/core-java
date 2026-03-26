package modifierpackage;


class Method1{

    public void methodA(){
        System.out.println("hello method A in method class");
    }

    // we can not override a final method
    public final void methodB(){
        System.out.println("hello method B in method class");
    }
}

// we can not inherit a final class

final class Method2{

    public void method1(){
        System.out.println("hello new method in method class");
    }
}

class  Method3 extends Method1{

    public void methodA(){
        System.out.println("hello method1 in method1 class");
    }

    /*public void methodB(){
        System.out.println("hello method1 in method1 class");
    }*/
}

public class FinalKeyDemo {

    public static void main(String[] args) {
        // we can not assign new value to a final variable
        final int num = 7;

        //num = 34;

        final int val;
        val = 21;
        //val = 40;
    }
}

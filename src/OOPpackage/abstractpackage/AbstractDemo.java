package OOPpackage.abstractpackage;


abstract class Tailor1{

    public void disply(){
        System.out.println("hello abstract");
    }

    public abstract void display1();
}

/*
   Note: it is not a most to have an abstract inside an abstract class, but it is a must to have
   an abstract class before you can declare and abstract method
 */

// abstract method cannot be in an ordinary class

/*
class TryMe{
      int v = 45;
      abstract void helooo(); // this cannot be here.
}
*/

// Concrete class (any class that inherit an abstract class)

class Tailor2 extends Tailor1{

    @Override
    public void display1(){

        System.out.println("hello abstract method in Tailor");
    }
}



public class AbstractDemo {

    public static void main(String[] args) {

        // Tailor t = new Tailor1(); we can not instantiate an abstract class
        Tailor2 t = new Tailor2();
        //Tailor1 t = new Tailor2();

        t.display1();
        t.disply();
    }
}

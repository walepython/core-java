package OOPpackage.abstractpackage;

class Reason{

    public void show(Number n){  // this number class inside this method parameter is coming from abstract class
        System.out.println("this is a number method");
    }

   /* public void show(Integer n){
        System.out.println("this is a Integer method");
    }

    public void show(Double n){
        System.out.println("this is a Double method");
    }

    public void show(Float n){
        System.out.println("this is a Float method");
    }*/

}
public class AbstractReason {

    public static void main(String[] args) {

        Reason r = new Reason();

        r.show(3412345678898765L);


    }
}

package OOPpackage.interfacepackage;

// what type of interface is this
interface Book{

    // public static final int x = 34;

    void show();

    default void show1(){
        //x = 56;
        System.out.println("this is a default method inside an interface ");
    }

    default void show2(){
        System.out.println("this is a second default method inside an interface ");
    }

    static void show3(){

        System.out.println("this is a static method inside an interface ");
    }

}

class Demo implements Book{

    public void show(){
        System.out.println("helloooooooooo");
    }
}
public class InterfaceMethod {

    public static void main(String[] args) {
        Book b = new Demo();

        b.show1();
        Book.show3();
        // System.out.println(Book.x)
    }
}

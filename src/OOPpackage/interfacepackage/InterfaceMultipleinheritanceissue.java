package OOPpackage.interfacepackage;

interface FirstInterface{
    int val = 12; // public static final

    default void show(){
        System.out.println("this is a method in the first interface");
    }
}

interface SecondInterface {
    int val = 12;

    default void show(){
        System.out.println("this is a method in the second interface");
    }
}

class MyNewdemo implements FirstInterface,SecondInterface{

    //static int = 18;

    public void show(){
        FirstInterface.super.show();
        SecondInterface.super.show();
    }
}
public class InterfaceMultipleinheritanceissue {

    public static void main(String[] args) {
        MyNewdemo d = new MyNewdemo();
        d.show();

        //System.out.println(FirstInterface.val);
        //System.out.println(MyNewdemo.val);
    }
}

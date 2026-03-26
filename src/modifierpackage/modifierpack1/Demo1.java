package modifierpackage.modifierpack1;


public class Demo1 {

    int x = 7; // that is...we can not access it outside the package
    public  int x1 = 7; // global access
    private  int t = 14; // we can only access this inside it class or through encapsulation
    protected int m = 12; // we can access this inside it class, inside another class in the same package
    // and in subclass inside the same package or subclass outside the package

    void showMethod(){
        System.out.println(t);
        System.out.println(m);

        System.out.println("this is the first show method");

    }

    public  void show(){
        show1();
        System.out.println("this is a show method which is public");
    }

    private void show1(){
        System.out.println("this is a show 1 method and is private"); //  we can only access this inside it class
    }

    protected void show2(){
        System.out.println("this is a show 2 method and is protected");
    }

    public final void show3(){
        System.out.println("this is a show 3 method ");
    }
}

package OOPpackage.abstractpackage;

abstract class Softcode{

    int r;
    static  int e = 32;
    public static int y = 32;
    public abstract void soft3();

    public void soft1(){

        System.out.println("hello soft1 method");
    }
}

public class AbstractAnonymus {

    public static void main(String[] args) {

        Softcode s = new Softcode()
        {
            @Override
            public void soft3() {
                System.out.println("hello soft3 method in anonymous class");
            }

            public void soft2(){
                System.out.println("hello soft2 method in anonymous class");
            }
        };

        s.soft1();
        s.soft3();
    }
}

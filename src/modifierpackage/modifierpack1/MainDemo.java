package modifierpackage.modifierpack1;


class AnotherModifier extends Demo1{

    void testme(){
        Demo1 demo = new Demo1();
        demo.m = 5;
    }
}



public class MainDemo {

    public static void main(String[] args) {

        Demo1 demo = new Demo1();
        demo.x = 6;
        demo.x1 = 34;
    //  demo.y = 10;
    //  demo.t = 2;
        demo.m = 5;

        demo.show();
    //  demo.show1();
        demo.showMethod();
        demo.show();
    }
}

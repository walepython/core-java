package OOPpackage.inheritance;


// we can not inherit more tha one class in java because of code ambiguity.
// that means to achieve multiple inheritance in java, we need an interface.

class Inverter1{
    public void show(){
        System.out.println("hello inverter1");
    }
}


class Inverter2{
    public void show(){
        System.out.println("hello inverter2");
    }
}

class Inverter3 extends Inverter1{
    public void show(){
        super.show();
        System.out.println("hello inverter3");
    }
}

public class MultipleinheritanceNotAllowed {

    public static void main(String[] args) {
        Inverter1 obj1 = new Inverter1();

        Inverter3 obj3 = new Inverter3();
        obj3.show();

    }
}

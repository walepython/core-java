package OOPpackage.interfacepackage;

interface Desk{
    // Note: any variable inside the interface is public,static,and finial by default.

    public static final int x = 5;

    int y = 45;
}

class Desk1 implements Desk{
    int m = 32;
    int b;
}
public class InterfaceVariable {

    public static void main(String[] args) {
        Desk1 d = new Desk1();
        d.m = 34;

        // Desk.y = 23;

        System.out.println(Desk.x);
    }
}

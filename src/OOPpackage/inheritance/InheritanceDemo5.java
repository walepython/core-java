package OOPpackage.inheritance;

// method overridden

class Test1{
    public void display(){
        System.out.println(" hello display in test1 ");
    }

    public void show(){
        System.out.println("hello show method in test1 class");
    }

    public void newShow(){
        System.out.println("hello newShow method in test1 class");
    }
}

class Test2 extends Test1{
    /*public void display(){
        System.out.println(" hello display in test2 class ");
    }*/

    @Override // this is annotation in java
    public void show(){
        // super.show(); we use this to print the same method in class test1 in this class
        System.out.println("hello show method in test2 class");
    }

    public void newShow(){
        System.out.println("hello newShow method in test2 class");
    }
}
public class InheritanceDemo5 {
    public static void main(String[] args) {
        Test2 t = new Test2();
        t.show();
       // t.display();
    }
}

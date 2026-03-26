package OOPpackage;


class Aptech1{

    public void show(){
        System.out.println("this is a show method in Aptech1 class");
    }

    public void show3(){
        System.out.println("this is a show3 method in Aptech1 class");
    }
}

class Aptech2 extends Aptech1{
    public void show(){
        System.out.println("this is a show method in Aptech2 class with an update");
    }

    public void show1(){
        System.out.println("this is a show ONE method in Aptech2 class");
    }
}

class Aptech3 extends Aptech1{

    public void show(){
        System.out.println("this is a show method in Aptech3  class with an update");
    }

    public void show5(){
        System.out.println("this is a show5 method in Aptech3 class");
    }
}
public class ReferenceObject {

    public static void main(String[] args) {

        // Aptech2 obj = new Aptech2();
        // obj.show();
        // or
        // new Aptech2().show();

        Aptech1 obj = new Aptech2();

        obj = new Aptech1(); // Dynamic Method Dispatch (another example of a run time polymorphism)

        obj = new Aptech3();

         //obj.show1();
         //obj.show3();
        // obj.show();

        // Note: in general, when dealing with reference of a parent class and object of a child class
        // any method we want to call must either be in both classes or must be in parent class alone
    }
}

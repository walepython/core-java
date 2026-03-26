package OOPpackage.inheritance;


class Demo1{

    public Demo1(){
        System.out.println(" this is the non parameter constructor in demo1 class");
    }

    public Demo1(int i){
        System.out.println(" this is an int parameter constructor in demo1 class");
    }

    public Demo1(int i, int j){
        System.out.println(" this is a double parameter constructor in demo1 class");
    }

}

class Demo2 extends Demo1{

    public Demo2(){
        //super();
        System.out.println(" this is the non parameter constructor in demo2 class");
    }

    public Demo2(int i){
        //super(i);
        System.out.println(" this is an int parameter constructor in demo2 class");
    }

    public Demo2(int i, int j){
        super(i,j);
        System.out.println(" this is a double parameter constructor in demo2 class");
    }

}
public class InheritanceConstructor {

    public static void main(String[] args) {
        // Demo1 d1 = new Demo1();
       // Demo1 d1 = new Demo1(4);

        Demo2 d = new Demo2();
        Demo2 d3 = new Demo2(7);
        Demo2 d2 = new Demo2(3,5);

    }
}

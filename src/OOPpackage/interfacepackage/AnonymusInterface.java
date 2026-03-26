package OOPpackage.interfacepackage;

interface MyDemo{

    void show();
    void show1();

}

/*class Test implements MyDemo{

    public void show(){
        System.out.println("this is a pen in test class");
    }

    public void show1(){
        System.out.println("this is a pen in test class");
    }
}*/


public class AnonymusInterface {

    public static void main(String[] args) {

        //MyDemo dem1 = new Test();
        //Test t1 = new Test();

        MyDemo dem1 = new MyDemo(){

            public void show(){
                System.out.println("this is a show method in anonymous class");
            }

            public void show1(){
                System.out.println("this is a show1 method in anonymous class");
            }
        };
        dem1.show();
        dem1.show1();
    }
}

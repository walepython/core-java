package methoddemopackage;

    /*
    A. classification based on parameter:
    1. non parameterized method
    2. parameterized method


    B. classification based on instance of the class:
    1. static or class method (these are the methods you call directly  using the class itself)
    2. instance or non-static methon (these are the methods you can call using the object of the class)
    */

public class methoddemo1 {

    // 1. non parameteriz method which are static
    // note: when we use void, it means the method will not return anything or we can not use the return keyword in the method

    static void anything(){
        System.out.println("this is my first method");
    }


    static int method1(){
        return 56;
    }

    public static String method2(){
        String name = "walepython";
        return name;
    }


    public static int anotherMethod(){
        return 45;
    }



    public static void main(String[] args) {

        // methoddemo1.anything();

        //anything();

//        System.out.println(methoddemo1.method1());
//        System.out.println(methoddemo1.method2());
//        int num = methoddemo1.anotherMethod();
//        System.out.println(num);

        methoddemo1 met = new methoddemo1();
        met.method3();
    }

    public void method3(){
        System.out.println("hello my new instant method");
    }
}

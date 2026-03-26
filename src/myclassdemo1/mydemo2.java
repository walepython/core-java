package myclassdemo1;

public class mydemo2 {
    // 2. parameterized method which are static or non-static

    public static void method1(int x){

        System.out.println("hello first parameter method with int:"+ x);

    }

    public static void method2(String var){

        System.out.println("hello second parameter method with String");

    }
    public static void method3(int x, float y){
        method2("name");
        System.out.println("hello third parameter method with int and float");

    }

    public static int method4(int x, int y){

      return x+y;

    }

    public static void main(String[] args) {
        method1(12);
        method2("hi");
        method3(3,5.4f);
        System.out.println(mydemo2.method4(12,7));

        mydemo2 var = new mydemo2();
        var.helloMethod("adewale",15);
    }
    void helloMethod(String name,int age){
        System.out.println("the name is: " +name+ " and the age is: "+age);
    }


}

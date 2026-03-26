package myclassdemo1;

public class mydemo5 {

    // polymorphism

    // polymorphism means many forms, that is when something appear in many ways.

    // (2 types)

    // 1. static or compile time polymorphism( example is method overloading and constructor over loading)
    // 2. dynamic or run time polymorphism (method overridden and dynamic method dispatch)


    // method overloading (this is when the same method is being use for  different task)

    static float projectMethod1(int num1, float num2){
        return num1 + num2;
    }

    static int projectMethod1(int s1, int s2){
        return s1 + s2;
    }

    static int projectMethod1(int num1, int num2,int num3){
        return num1 + num2 + num3;
    }

    static double projectMethod1(int num1, long num2){
        return num1 + num2;
    }

    static String projectMethod1(int num1){
        return "my age is"+num1 ;
    }

    public static void main(String[] args) {
        System.out.println(projectMethod1(6));

        String name = "king";

        //System.out.println(mydemo5.projectMethod1(6,8));
    }
}

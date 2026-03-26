package myclassdemo1;
import java.util.Arrays;

public class mydemo3 {
    public void method1(){
        System.out.println("this is a method1 and is non-static");
    }

    public static void main(String[] args) {

        mydemo3 var = new mydemo3();

        var.method1();

        System.out.println(var.newMethod2(3));

        System.out.println(Arrays.toString(methodNew()));
        
        int [][] numbers = {{3,5,7},{34,56,9}};

        System.out.println(Arrays.deepToString(var.newMethod1(numbers)));
    }

    public static String[] methodNew(){
        String [] lang = {"python","java"};

        return lang;
    }

    public int[][] newMethod1(int [][] arg){

        return arg;
    }

    boolean newMethod2(int x){
        return true;
    }
}

package ExcersisPackage;

import java.util.Scanner;

class Maxnum{

    public int max(int x,int y,int z){
        int max2 = x;
        if(max2 < y ){
            max2 = y;
        }
        if (max2 < z) {
            max2 = z;
        }
        return max2;
    }

    public Double max(Double x,Double y,Double z){
        Double max2 = x;
        if(max2 < y ){
            max2 = y;
        }
        if (max2 < z) {
            max2 = z;
        }
        return max2;
    }
}

class Circle{
    int radius;
    public double getArea(){
        double area = 3.14*(radius*radius);
        return area;
    }
    public double getPerimiters(){
        double perimiter = 2*(3.14*radius);
        return perimiter;
    }

    public Circle(int radius) {
        this.radius = radius;
    }

    public Circle() {
        this.radius = 1;
    }
}

class FakeCircle extends Circle{
    int fakeRadius;

    public FakeCircle(int radius, int fakeRadius) {
        super(radius);
        this.fakeRadius = fakeRadius;
    }

    /*public FakeCircle(int fakeRadius) {
        this.fakeRadius = fakeRadius;
    }*/

    public double getArea(){
        double s = radius;

        if (fakeRadius > radius) {
            s = fakeRadius;
        }

        double area = 3.14*(s*s);
        return area;
    }
}
public class ClassTest2 {
    public static void main(String[] args) {

        Circle cr = new Circle(7);
        FakeCircle fk = new FakeCircle(7,4);
        System.out.println(cr.getArea());
        System.out.println(fk.getArea());
        //System.out.println(cr.getPerimiters());

        /*Scanner sc = new Scanner(System.in);
        System.out.println("Enter num: ");
        int num = 0,max =0;
        num = sc.nextInt();
        max =num;
        while (num !=0){
            System.out.println("Enter num: ");
            num = sc.nextInt();
            if( num > max){
                max = num;
            }
        }
        System.out.println("max is " + max);
        System.out.println("num is " + num);*/

        // Question 3ai

        // what is the output of the following code = max =5,num=0;
        // Question 3aii
        // is max = 0 ,num = 0;

        // Question 3aiii
        // the file part fist like File class

        // Question 3aiv
         /*int num2[] = {2,3,4,5,0};
         //or
         int[] num3 = new int[5];*/

        // Question 3b
       // nextLine() = we use this to axcept a sting;
        //nextInt() = we use this to axcept a Integer;
        //nextDouble() =we use this to axcept a Double;
        //nextFloat() = we use this to axcept a Float;

        // Question 3C
         //  Explain the concept: "Immutability of String objects". Give a clear example.in java

        /*Once a String object is created, its value cannot be changed.

        If you try to modify a string, Java does not change the original object.
        Instead, it creates a new String object.*/

        // Question 3D
       /* Maxnum mass = new Maxnum();
        System.out.println(mass.max(5,7,50));
        System.out.println(mass.max(3.0,5.0,2.0));*/

    }

}

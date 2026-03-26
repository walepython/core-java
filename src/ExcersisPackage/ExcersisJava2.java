package ExcersisPackage;


public class ExcersisJava2 {
    public static int addnum(int x, int y){
        return x + y;
    }

    public void  Swapnum(int a, int b){
        int c = a;
        a = b;
        b = c;

        System.out.println("After Swaping a = " + a + " and b ="+b);

    }
    // Write a Java Program to convert Integer numbers and Binary numbers.
     static void convertTobinary(int n){
        int[] binary = new int[1000];

        // counter for binary array
        int count = 0;
        while (n > 0){
            // storing remainder in binary array

            binary[count] = n % 2;
            n = n/ 2;
            count ++;
        }

         // printing binary array in reverse
         for (int j = count - 1; j >= 0; j--)
             System.out.print(binary[j]);

    }
    // Write a Program to Find Factorial of a Number in Java.

    static void factorial(int x){
        int fact = 1;
        for(int i = 1; i <= x;i++){
            fact*=i;
        }
        System.out.println("Factorial of " + x + " is: " + fact);

    }
    // Write a Java Program to Add two Complex Numbers.

    static void addcomplex(int y,int xi,int j, int ki){
        int res1 = y + j;
        int res2 = xi + ki;
        System.out.println(res1 + "+" + res2+"i");
    }

    // Write a Program to Calculate Simple Interest in Java

    public  void sI(int p, int r, int t){
        int si =( p * r * t)/ 100;
        System.out.println(" the simple interest is: " + si);
    }

static class Motorcycle {
    String make;
    String color;
    boolean engineState;
    void startEngine() {
        if (engineState == true)
            System.out.println(" the engine is already on");
        else {
            engineState = true;
            System.out.println(" the engin is on");
        }
    }
    void showAtts() {
        System.out.println("This motorcycle is a "
                + color + " " + make);
        if (engineState == true)
            System.out.println("The engine is on.");
        else System.out.println("The engine is off.");
    }
}


    public static void main(String[] args) {
       /* System.out.println(ExcersisJava2.addnum(2,3));

        int x =2;
        int y = 3;
        int res = x + y;
        System.out.println(res);*/

/*        ExcersisJava2 obj = new ExcersisJava2();
        obj.Swapnum(7,9);

        int a = 5;
        int b = 4;
        System.out.println("Before Swaping a = "+ a + " and b ="+ b);
        int c = a;
        a = b;
        b = c;

        System.out.println("After Swaping a = " + a + " and b ="+b);*/

         /*ExcersisJava2.factorial(5);
        ExcersisJava2 obj = new ExcersisJava2();
         obj.sI(10000,5,5);*/

//        int n = 10;
//        System.out.println("Decimal - " + n);
//        System.out.print("Binary - ");
//        ExcersisJava2.convertTobinary(n);
//        System.out.println();
//        ExcersisJava2.addcomplex(1,2,4,5);
        /*System.out.println();
        System.out.println(1%2);
        System.out.println();
        System.out.println(1/2);*/
        Motorcycle m = new Motorcycle();
        m.make = "Yamaha RZ350";
        m.color = "yellow";
        System.out.println("Calling showAtts...");
        m.showAtts();
        System.out.println("--------");
        System.out.println("Starting engine...");
        m.startEngine();
        System.out.println("--------");
        System.out.println("Calling showAtts...");
        m.showAtts();
        System.out.println("--------");
        System.out.println("Starting engine...");
        m.startEngine();
    }
}

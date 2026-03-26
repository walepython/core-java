package ExceptionPackage;

public class ExceptionIntro {

    public static void main(String[] args) {

        // checked exception (example is BufferedReader)
        // Unchecked exception ( example are ArithmeticException etc).

        // Statement

        // 1. Normal statement: int x = 5;
        // 2. Critical statement:  k = i/j;


        int i,j,k;

        i = 50;
        j = 0;

        int nums[] = {10,5,6};
        // System.out.println(i/j);
        // System.out.println(nums[4]);


        try{
            System.out.println("hellow Exception");
            k = i/j;

            System.out.println("the value of k is "+k);
            //System.out.println(nums[7]);
            System.out.println("hello new Exception");
        }

        catch (ArithmeticException p){
            System.out.println("can not divide by 0");
        }

        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("out of range");
        }
    }
}

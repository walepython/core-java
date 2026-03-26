package ExceptionPackage;

public class ExceptionDemo1 {

    public static void main(String[] args) {

        int i,j,k;
        i = 50;
        j = 10;

        int ar[] = {4,5,6};

        try{
            k = i/j;
            //System.out.println("the value of k is "+ k);
            System.out.println(ar[5]);
        }
       /* catch (ArithmeticException e){
            System.out.println("can not divisible by zero");
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("out of range ");
        }*/

        // combining two Exceptions

        catch (ArithmeticException|ArrayIndexOutOfBoundsException e1){
            System.out.println(e1.getMessage());
            //System.out.println("can not divisible by zero");
            System.out.println("Hello an exception");
        }
    }
}

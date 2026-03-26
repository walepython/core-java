package ExceptionPackage;

import java.sql.Statement;

public class ExceptionDemo5 {

    public static void main(String[] args) {

        // Statement
        // 1. Normal statement: int x = 5;
        // 2. Critical statement

        int i,j;
        int k;
        i = 5;
        j = 2;

        try{
            k = i+j;

            if(k<10){
                //throw new ArithmeticException("value is too small exception");
                throw new WaleException("hello waminisce Exception");
                //throw new Exception();
            }
            System.out.println(k);
        }
       /* catch (ArithmeticException e){
            System.out.println("the value of k must not less than 10");
        }

        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("No something went wrong");
        }*/
        catch (WaleException e){
            System.out.println("this is an error from waminisce");
        }
        /*catch (Exception e){

        }*/
        finally {
            System.out.println("Bye");
        }
    }
}

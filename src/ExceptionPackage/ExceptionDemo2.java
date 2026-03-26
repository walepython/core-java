package ExceptionPackage;

public class ExceptionDemo2 {

    public static void main(String[] args) {

        //why finally block?
        // if you consider Exception class before other subclass , what we happen
        // Note: Exception class is a generic exception, that is, it is the superclass for all the exceptions.

        int i,j,k;
        i = 50;
        j = 10;

        int ar[] = {4,5,6};

        try{
            k = i/j;
            System.out.println("the value of k is "+ k);
            //System.out.println(ar[4]);
            System.out.println("good bye");
        }
        /*catch (Exception e){
            System.out.println("something went wrong");
        }*/

        catch (ArithmeticException e){
            System.out.println("can not divide by zero");
            //System.out.println("good bye");
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("out of range");
            //System.out.println("good bye");
        }
        catch (Exception e){
            System.out.println("something went wrong");
        }

    }
}

package OOPpackage.company;

public class WrapperDemo {

    public static void main(String[] args) {

        // wrapper class

        int val =12;

        //int v = val;

        // int,float,double
        //Double val1 = Double.valueOf(val);

        Integer val1 = Integer.valueOf(val); // Boxing or Wrapping (converting primitive type to a reference type )
        //System.out.println(val1);

        int val2 = val1.intValue(); // unboxing or unwrapping (converting reference type to primitive type)

        // or

        int num = 15;

        Integer num1 = num; // autoboxing or autowrapping

        int num3 = num1; // autounboxing or autounwrapping

        // Note: Integer class is a wrapper class for primitive type int.

        // Float -> float
        // Double -> double
        // Byte -> byte
        // Boolean -> boolean



    }
}

package ExceptionPackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ExceptionDemo4 {

    // intro to throw key word to suppress exception.
    // Note: we always use throws key ward with a method

    public static void main(String[] args)throws IOException,ArithmeticException {

        /*int i,j;
        int k;
        i = 50;
        j = 10;*/

       // InputStreamReader inp = new InputStreamReader(System.in);

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int ar[] = {4,5,6};
        System.out.println("enter i");
        int i = Integer.parseInt(br.readLine());

        System.out.println("enter j");
        int j = Integer.parseInt(br.readLine());

        int k = i / j;
        System.out.println("value of i is " + k);
     /*
        try{
            System.out.println("enter i");
            int i = Integer.parseInt(br.readLine());

            System.out.println("enter j:50");
            int j = Integer.parseInt(br.readLine());

            int k = i / j;
        }
        catch (IOException e){
            System.out.println("no this is not the expected data type");
        }*/
    }
}


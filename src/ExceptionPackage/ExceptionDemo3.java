package ExceptionPackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ExceptionDemo3 {

    public static void main(String[] args) {

        // statement
        // Normal statement: int x = 5;
        // Critical statement;

        int i,j,k;
        i = 50;
        j = 10;

        double m = 0;

        InputStreamReader inp = new InputStreamReader(System.in);

        BufferedReader br = new BufferedReader(inp);
        //BufferedReader br1 = new BufferedReader(new InputStreamReader(System.in));

        // int num = br.readLine();

        int ar[] = {4,5,6};
        try{
           // System.out.println(" enter your name");
           // String name1 = String.valueOf(br.readLine());

            System.out.println("enter i: ");
            i = Integer.parseInt(br.readLine());
            System.out.println("my num is "+ i);
            //System.out.println("enter j: ");
            // m = Double.parseDouble(br.readline());

            //k = i/j;
           // System.out.println("the value of k is "+ k);
            //System.out.println(ar[4]);

        }catch (ArithmeticException e){
            System.out.println("can not divide by zero");
        }
        catch (NumberFormatException n){
            System.out.println("wrong data");
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("out of range");
        }
        catch (IOException e){
            System.out.println("no this is not the expected data type");
        }
        catch (Exception e){
            System.out.println("something went wrong");
        }
        finally {
            if(i>j){
                System.out.println("Good bye for now");
            }
            else{
                System.out.println("Goodbye finally");
            }
        }


    }
}

package OOPpackage.company;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Scanner;

public class BigNumber {

    public static void main(String[] args) {

         long num = 4652748658262846L;

       /* BigInteger num1 = new BigInteger("45");
        BigInteger num2 = new BigInteger("4534334372888883746664632728283746465775899392837467838282737474");
        BigInteger num3 = new BigInteger("10");
        BigDecimal num4 = new BigDecimal("23.7");
*/

        //System.out.println(num2);
        //System.out.println(num1+num3);// bignumber can not perform aritimetic operation onless method

        // System.out.println(num1.add(num3));
        //System.out.println(num1.subtract(num3));

        // int m = 5;
        // int p = 4;

        // reminder

     /*   if (m>p){
            System.out.println("Hello");
        }
        else {
            System.out.println("Hiiiii");
        }*/

        // this can not work for BigInteger and BigDecimal

       /* if (num1 > num3){
            System.out.println("Hello");
        }
        else {
            System.out.println("Hiiiii");
        }*/

        BigInteger num1 = new BigInteger("55");
        BigInteger num2 = new BigInteger("35");
        //System.out.println(num1.compareTo(num2));
        int cov = num1.compareTo(num2);

        // class work

        if (num1.equals(num2)){
            System.out.println("the value of num1 is equal to value of num2");
        } else if (cov == 1) {
            System.out.println("the value of num1  is greater than  num2 ");
        }else {
            System.out.println("the value of num1  is less than  num2 ");
        }

       /* if (num1.compareTo(num2) ==1){
            System.out.println("yes this is greater");
        }else if (num1.compareTo(num2) ==0){
            System.out.println("they are the same");
        }else {
            System.out.println("noo this is less");
        }*/

        //System.out.println(num2);
        // System.out.println(num1.compareTo(num3) == 1);

        //use the conditional statement and

        //Scanner sc = new Scanner(System.in);
        //BigInteger n = sc.nextBigInteger()

    }
}

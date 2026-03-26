package myclassdemo1;

import java.util.Arrays;

public class mydemo6 {
    // usefullness of methods

    // if we are to write a java code to sum all values from a number to a particular number, then
    // we should use a method

    public static int addNum(int x, int y){

        int sum = 0;
        for(int i =x; i<y;i++){

            sum+=i;
        }
        return sum;
    }

    // if we are to write a java code to sum all even numbers from a number to a particular number, the
    // we should use a method

    public static int addEvenNum(int x, int y){

        int my_sum = 0;
        for(int j =x; j<y;j++){
           if(j%2 == 0) {
               my_sum += j;
           }
        }
        return my_sum;
    }


    // if we are to write a java code to give the multiplication table of any number
    // we should use a method


    public static void table(int x){


        for(int j =x; j<=12;j++){
            System.out.println(x+ "x" + j+ "="+ x*j);
        }

    }

    // if we are to write a java code to sum all even numbers from an array of integer
    // we should use a method


    public static int addEvenNumArray(int[] nums){

        int my_sum = 0;
        for(int j:nums){
            if(j%2 == 0) {
                my_sum += j;
            }
        }
        return my_sum;
    }

    // the product of odd number array in two dimentional array

    public static int addoddNumArray(int[][] nums){

        int product = 1;
        for(int k[]:nums) {
            for (int j : k) {
                if (j % 2 != 0) {
                    product *= j;
                }
            }
        }
        return product;
    }

    public static void main(String[] args) {
//        System.out.println(addNum(10,30));
//        System.out.println(addEvenNum(10,50));
//        table(120);

        int [] val1 = {3,4,8,21,5,7,};
        int [] val2 = {13,14,2,1,3,7,};
        //System.out.println(addEvenNumArray(val2));
        int [][] val3 = {{3,4,8,22,5,7,},{13,14,2,10,3,7,}};
        System.out.println(addoddNumArray(val3));
    }
}

package ExcersisPackage;

import java.util.Arrays;
import java.util.Scanner;

/*
// hybride inheritance ( combination of singlelevel,multilevel and hirarchical inheritance)

class Father {
    public void fatherMethod() {
        System.out.println(" this is my House");
    }
}
class Firstchild extends Father{

    public void firstchildMethod(){
        System.out.println(" I am the first child");
    }

}
class Secondchild extends Firstchild{

    public void secondchildMethod(){
        System.out.println(" I am the second child");
    }

}

class Lastchild extends Father{

    public void lastchildMethod(){
        System.out.println(" I am the last chid ");
    }

}
*/

// define a class, inside the class define a member class inside that member class define a static method
// define a static class inside the static class, define a static method

class Test{

    class inner1{

        static void method1(){
            System.out.println(" this is a static method inside inner1 member class");
        }
    }

    static class inner2{

        static void method2(){
            System.out.println(" this is a static method inside inner2 static class");
        }
    }
}


public class ExcersisJavaClass {
    public static void main(String[] args) {

        Test myTest = new Test();
        Test.inner1 myTest2 = myTest.new inner1();
        myTest2.method1();

        Test.inner2 mytest3 = new Test.inner2();
        mytest3.method2();

        // or
        new Test.inner2().method2();
//        Scanner info = new Scanner(System.in);
//        System.out.println("enter the value of x: ");
//
//        double x = info.nextDouble();
//
//        System.out.println("enter the value of y: ");
//
//        double y = info.nextDouble();
//
//        double numerator = Math.pow(x,2) + Math.pow(y,3);
//        double denominator = x + y;
//
//        double res = Math.sqrt((numerator)/denominator);
//
//        System.out.println("the value of res is: " + res);





       /* Scanner info2 = new Scanner(System.in);
        System.out.println("enter the value of x: ");

        double x = info2.nextDouble();

        System.out.println("enter the value of y: ");

        double y = info2.nextDouble();

        System.out.println("enter the value of z: ");

        double z = info2.nextDouble();

        double numerator = Math.sqrt(x + Math.pow(y,2) + Math.pow(z,3));
        double denomirator = 2*Math.pow(x,3) + Math.pow(y,1.0/3) + z ;

        double result = Math.pow((numerator/denomirator),1.0/4);
        System.out.println("the total result is " + result);

        */

        // assignment under conditional statement

        /*Scanner num = new Scanner(System.in);
        System.out.println("enter your age: ");

        int num1 = num.nextInt();

//        System.out.println("enter your salary: ");
//
//        int num2 = num.nextInt();

        if (num1 < 0){
            System.out.println("invalid age");
        }
        else if (num1 <= 7){
            System.out.println("Child ticket: 10$");
        }
        else if (num1 >= 8 && num1 <= 17){
            System.out.println("Teenager ticket: 15$");
        }
        else{
             if (num1 >= 18){
                 System.out.println("enter your salary: ");

                 int num2 = num.nextInt();
                 if (num2 < 0 ){
                     System.out.println("invalid salary");
                 }
                 else if (num2 <= 1000 ){
                     System.out.println("reduces adult ticket 1: 20$ ");
                 }
                 else if (num2 >= 1001 && num2 <= 2000 ){
                     System.out.println("reduces adult ticket 2: 25$ ");
                 }
                 else{
                     System.out.println("Adult ticket: 30$ ");
                 }


            }
        }*/

        // collect an interger from the user, if the value is divisible by 3 only , print the number is multiple of 3 only
        //  if the value is divisible by 5 only, print the number is a multiple of 5 only
        // if the value is divisible by boyh 3 and 5, print the number is a multiple of 3 and 5


        /*Scanner input = new Scanner(System.in);
        System.out.println("enter any interger number:  ");

        int num1 = input.nextInt();
        if(num1 % 3 == 0 && num1 % 5 == 0){
            System.out.println(num1 + " is multiple of 3 and 5 only");
        }
        else if(num1 % 3 == 0){
            System.out.println(num1 + " is multiple of 3 only");
        }

        else if(num1 % 5 == 0){
            System.out.println(num1 + " is multiple of 5 only");
        }
        else{
            System.out.println(num1 + " is not a multiple of 3 and 5 only");

        }*/

        /*Scanner input = new Scanner(System.in);
        System.out.println("enter any interger number:  ");

        int num1 = input.nextInt();
        int sum =0;

        for(int i = 1;i<=num1;i++){
            if (i % 2 == 0)
                sum+=i;

            // System.out.println(sum);
        }
        System.out.print(sum);*/

        /*Scanner value = new Scanner(System.in);
        System.out.println("enter a value");
        int user;
        int num = value.nextInt();
        for (int j=1; j<=12;j++){

                user=num*j;
            System.out.println(num +"x"+j+ "="+ user);
        }*/



        //  ass
        // write a code to give the sum of all the numbers that are divisible by 3 and 5 from 1 to
        // the number collected from the user

//       Scanner input = new Scanner(System.in);
//        System.out.println("enter a value: ");
//        int num2 = input.nextInt();
//        int sum =0;
//        for(int i=1; i<=num2;i++){
//            if(i%3 == 0 && i%5 ==0){
//                sum+=i;
//
//            }
//            System.out.println(i);
//
//        }
//        System.out.println("The sum of numbers divisible by 3 and 5 up to " + num2 + " is " + sum);
//        input.close();


       /* Scanner input = new Scanner(System.in);
        System.out.println("enter a value: ");
        int num2 = input.nextInt();
        int sum =0;
        for(int i=1; i<=num2;i++){
            if(i%3 == 0 || i%5 ==0){
                sum+=i;

            }
            System.out.println(i);

        }
        System.out.println("The sum of numbers divisible by 3 and 5 up to " + num2 + " is " + sum);
        input.close();*/


        /*for(int k=0;k<4;k++){
            System.out.println("# # # #");
        }*/

       /* for(int k=0;k<4;k++){

            for(int m=0;m<4;m++){

                System.out.print("# ");
            }
            System.out.println();
        }*/
       /*  int n =5;
        for(int k=0;k<n;k++){

            for(int m=1;m<=k;m++){

                System.out.print("# ");

            }

            System.out.println();
        }*/

        /*for(int k=4;k>=1;k--){

            for(int m=1;m<=k;m++){

                System.out.print("# ");

            }

            System.out.println();
        }*/

   /* to get this shape   # # # #
                          #     #
                          #     #
                          # # # #

        for(int k=0;k<4;k++){

            for(int m=0;m<4;m++){
                if ((k==1 || k==2) && (m==1 || m==2)) {

                    System.out.print("  ");
                }
                else{
                    System.out.print("# ");
                }
            }

            System.out.println();
        }*/

        // assignment

        // sum of prime numbers
        // collect an integer from  user, then give the sum of all the prime number from 1 to that number

        /*Scanner input = new Scanner(System.in);
        System.out.println("enter any number: ");

        int val = input.nextInt();
        int sum = 0;
        for(int i=2;i<val;i++){
            int count = 0;

            for(int j=1;j<=i;j++){
                if(i%j==0){
                    count+=1;

                }
            }
            if(count==2){
                sum+=i;
                System.out.println(sum);
            }
        }
        System.out.println("sum of prime number less than " + val + " = " + sum);*/


       /* Scanner mySubject = new Scanner(System.in);
        System.out.println("enter the number of subject: ");
        int subject = mySubject.nextInt();

        double totalscore = 0;
        int count=1;
        while (count <=subject){
            System.out.println("Enter score s for each score");
            double score = mySubject.nextDouble();
            totalscore += score;
            count++;

        }
        System.out.println("Average Grade: "+ totalscore/count);*/


        /*Scanner input = new Scanner(System.in);
        System.out.println("enter subject: ");

        int val = input.nextInt();
        double sum = 0;
        for(int i=1;i<=val;i++){
            System.out.println("Enter score s for each score: ");
            double score = input.nextDouble();
            sum += score;

        }
        System.out.println("Average Grade: "+ sum/val);*/

       /*int i=1;
        while(i<4) {
            if (i==2){
                System.out.println("na here we stop");
                break;
            }
            System.out.println("we are still going");
            i++;
        }*/




//        int j = 1;
//        while (j < 4) {
//            if (j % 2 == 0) {
//                j++;
//                continue;
//            }
//            System.out.println(j);
//            j++;
//        }
        /*int g = 1;
        while (g < 4) {
            if (g!=2){
                System.out.println(g);
            }
            g++;
        }*/

        // reminder
        /*int j = 12;
        while (j<5) {
            System.out.println(j);
            j++;
        }*/

       // do while loop

        /*int j = 15;
        do{
            System.out.println("welcome to java class");
            j++;
        }
        while (j<5);*/

        // one dimentional array

       /* int [] array1 = new int[5];

        array1[0] = 23;
        array1[1] = 34;
        array1[2] = 27;
        array1[3] = 56;
        array1[4] = 59;

        int [] array2 = {35,67,89,70};
        System.out.println(Arrays.toString(array2));

        String [] array3 = {"apple","banana","orange"};
        System.out.println(Arrays.toString(array3));
*/


    }


}

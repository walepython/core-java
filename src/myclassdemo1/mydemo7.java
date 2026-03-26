package myclassdemo1;

public class mydemo7 {
    // Recursion (this is when a methond is calling itself)

    public static int sumOfNum(int x){
        int sum = 0;

        if(x>0){
            sum = x + sumOfNum( x-1);
            return sum;
        }
        else{
            return sum;
        }

    }
   /* sumOfNum(5) = 5 +sumOfNum(4)
    sumOfNum(4) = 4 +sumOfNum(3)
    sumOfNum(3) = 3 +sumOfNum(2)
    sumOfNum(2) = 2 +sumOfNum(1)
    sumOfNum(1) = 1 +sumOfNum(0) 1 + 0

     sumOfNum(5) = 5 + 4 + 3 + 2 + 1 + 0
     sumOfNum(4) = 4 + 3 + 2 + 1 + 0
     sumOfNum(3) = 3 + 2 + 1 + 0
     sumOfNum(2) = 2 + 1 + 0
    */


    public static int power(int x, int y){
        int result = 1;

        if(y>0){
            result = x * power(x, y-1);

        }
       return result;

    }


    /*power(3,4) = 3 * power(3,3)
    power(3,3) = 3 * power(3,2)
    power(3,2) = 3 * power(3,1)
    power(3,1) = 3 * power(3,0) = 3 * 1

    power(3,4) = 3 * 3 *3 * 3 * 1
    power(3,3) = 3 * 3 *3  * 1
    power(3,2) = 3 * 3 * 1
    power(3,1) = 3 * power(3,0) = 3 * 1
*/

    // class work(do for factorial)
    // 5! = 5 x 4 x 3 x 2 x 1


    public static int factorial(int k){
        int sum = 1;

        if(k>0){
            sum = k * factorial( k-1);
            return sum;
        }
        return sum;


    }

    /*factorial(5) = 5 x 4 x 3 x 2 x 1
    factorial(4) = 4 x 3 x 2 x 1
    factorial(3) = 3 x 2 x 1
    factorial(2) = 2 x 1
    factorial(1) = 1

    factorial(5) = 5 * factorial(4)
    factorial(4) = 4 * factorial(3)
    factorial(3) = 3 * factorial(2)
    factorial(2) = 2 * factorial(1)
    factorial(1) = 1 * factorial(0) 1*0
*/


    // assignment

    public static int powerSumOfArry(int[] nums){
        int sum = 0;
        for(int j:nums){
            if(j%2 == 0){
                sum+=j;
            }
        }
        sum *=  sum;

        return sum;
    }


    public static String method2(String var) {
        char[] vowel = {'a','e','i','o','u'};
        int count = 0;
        String foundVowels = "";
        for (char i=0;i<var.length();i++) {
            for (char j : vowel) {
                if (var.charAt(i) == j) {
                    count += 1;
                    foundVowels += j;
                }
            }
        }
        if (count >= 2) {
            return "the vowels letter here is " + count + "and is " + foundVowels;
        } else {
            return "the vowel letter here is " + count + "and is " + foundVowels;
        }


    }

    public static void main(String[] args) {
        //System.out.println(sumOfNum(5));
        //System.out.println(power(3,4));
        int [] val1 = {3,4,8,21,5,7,};
       // System.out.println(factorial(5));
        System.out.println(powerSumOfArry(val1));
       // System.out.println(method2("penaples"));
    }
}

package myclassdemo1;

public class mydemo4 {
    // adding numbers
    public static int add1(int x, int y){
        return x+y;
    }

    public static int addNewMethod(double x, int y){
        return (int)x+y;

    }

    public static double add2(int x, int y,int z){
        return x+y+z;

    }
    public static double add3(int x, int y,int z,int k){
        return x+y+z+k;

    }
    public static double allAdd(int...val){
        double sum =0;
        for(int k:val){
            sum+=k;
        }
        return sum;
    }

    public static void main(String[] args) {

        System.out.println(mydemo4.add1(3,2));
        System.out.println(mydemo4.add2(3,2,4));
        System.out.println(mydemo4.add3(3,2,5,6));
        System.out.println(allAdd(3,9,6,8,9,34,67,54));


        // reminder

        int [] nums = {4,5,3,12};
        double sum =0;

        for (int x=0;x<nums.length;x++){
            sum+=nums[x];
        }
        System.out.println(sum);

        // or

        for (int m:nums){
            sum+=m;
        }
        System.out.println(sum);


    }

}

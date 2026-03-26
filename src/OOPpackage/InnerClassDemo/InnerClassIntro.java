package OOPpackage.InnerClassDemo;

// System.out.println: out is a static variable(field) inside the System class
// so, inside System class, there is a line like this
//  public static final PrintStream out = null;

// inner class : there are three type of inner class

// 1. Member class
// 2. Static class
// 3. anonymous class

class Erudite1{
    int x = 10;

    public void my_outer(){
        System.out.println(" this is an outer method");
    }



    class Inner {  // member class
        int y = 15;

        public void my_inner() {
            System.out.println("this is the inner method");
        }

    }

    static class Inner1 {  // static class
        int m = 25;

        public void my_inner1() {
            System.out.println("this is the inner1 method in a static class");
        }


    }


}
public class InnerClassIntro {

    public static void main(String[] args) {

         Erudite1 myOuterObj = new Erudite1();

        // myOuterObj.my_outer();
        // System.out.println(myOuterObj.x);

        // note: we cannot create the object of inner class directly

        // Inner myInner = new Inner(); like this is wrong

        // Erudite1.Inner myInner = myOuterObj.new Inner();
        // myInner.my_inner();

        Erudite1.Inner1 myInner1 = new Erudite1.Inner1();
        // myInner.my_inner();
        myInner1.my_inner1();
        //or
        new Erudite1.Inner1().my_inner1();

    }
}

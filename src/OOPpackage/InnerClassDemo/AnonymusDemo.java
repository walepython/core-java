package OOPpackage.InnerClassDemo;


class Test1{

    public void show(){
        System.out.println("this is a show method in Test1 class");
    }

    public void show1(){
        System.out.println("this is a show1 method in Test1 class");
    }
}

class Test2 extends Test1{

    public void show(){
        System.out.println("this is a show method in Test2 class");
    }
}
public class AnonymusDemo {

    public static void main(String[] args) {
        //Test2 t = new Test2();
        /*Test1 t = new Test1();
        t.show();*/

        Test1 ts = new Test1()
        {
          public  void show(){
              System.out.println("this is a show method in Anonymus class");
          }
        };
        ts.show();

        /*Test1 t = new Test1()
        {
            public  void show6(){
                System.out.println("this is a show method in Anonymus class");
            }
        };
        t.show6();*/

       /* Test2 t = new Test2()
        {
            public  void show1(){
                System.out.println("this is a show1 method in Anonymous class");
            }
        };
        t.show();*/

        // if there is a method in anonymous class but not in original class,
        // then will not be able to call that method

        Test1 t = new Test1()
        {
            public  void show(){
                System.out.println("this is a show method in Anonymous class");
            }

            public  void show1(){
                System.out.println("this is a show1 method in Anonymous class");
            }

            public  void show2(){
                System.out.println("this is a show2 method in Anonymous class");
            }
        };

        Test1 t1 = new Test1()
        {
            public  void show(){
                System.out.println("this is a show method in second Anonymous class");
            }

        };

        /*t.show();
        t.show1();
        t.show2();*/

        // in summary, when the only purpose of a class is just to override a method from another class
        // then anonymous class is the best option to use
    }
}

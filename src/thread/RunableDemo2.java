package thread;

/*class Demo5 implements Runnable{

    public void run(){
        for(int i=1; i <=20; i++){
            System.out.println("hellooo");
            // Two ways to handle the exception
            //Thread.sleep(1000);
            try{ Thread.sleep(1000);} catch (Exception e){}
        }
    }
}*/


/*class Demo6 implements Runnable{

    public void run(){
        for(int i=1; i <=20; i++){
            System.out.println("hiiiii");
            // Two ways to handle the exception
            //Thread.sleep(1000);
            try{ Thread.sleep(1000);} catch (Exception e){}
        }
    }
}*/
public class RunableDemo2 {

    public static void main(String[] args) {

        //Demo3 d1 = new Demo5();
        //Demo4 d2 = new Demo6();

        /*Runnable d1 = new Runnable() {

            public void run() {
                for(int i=1; i <=20; i++){
                    System.out.println("hellooo");
                    try{ Thread.sleep(1000);} catch (Exception e){}
                }
            }
        };*/

        /*Runnable d2 = new Runnable() {

            public void run() {
                for(int i=1; i <=20; i++){
                    System.out.println("hiiiii");
                    try{ Thread.sleep(1000);} catch (Exception e){}
                }
            }
        };*/

        // OR

        Thread t1 = new Thread(new Runnable() {

            public void run() {
                for(int i=1; i <=20; i++){
                    System.out.println("hellloo");
                    //Thread.sleep(1000);
                    try{ Thread.sleep(1000);} catch (Exception e){}
                }
            }
        });

        Thread t2 = new Thread(new Runnable() {

            public void run() {
                for(int i=1; i <=20; i++){
                    System.out.println("hiiiii");
                    //Thread.sleep(1000);
                    try{ Thread.sleep(1000);} catch (Exception e){}
                }
            }
        });

        //Thread t1 = new Thread(b1);
        //Thread t2 = new Thread(b2);

        t1.start();
        try{Thread.sleep(100);}catch (Exception e){}
        t2.start();
    }
}

package thread;

// Working with runnable interface

class Softcode{
    public void helloo(){
        System.out.println("helloo Method");
    }
}

class Demo3 extends Softcode implements Runnable{
    public void run(){
        for(int i=1; i <=20; i++){
            System.out.println("hellloo");
            //Thread.sleep(1000);
            try{ Thread.sleep(1000);} catch (Exception e){}
        }
    }
}

class Demo4 implements Runnable{

    public void run(){
        for(int i=1; i <=20; i++){
            System.out.println("hiiiii");
            // Two ways to handle the exception
            //Thread.sleep(1000);
            try{ Thread.sleep(1000);} catch (Exception e){}
        }
    }
}
public class RunnableDemo1 {

    public static void main(String[] args) {

        //Demo3 d1 = new Demo3();
       // Demo4 d2 = new Demo4();

        Runnable b1 = new Demo3();
        Runnable b2 = new Demo4();

        Thread t1 = new Thread(b1);
        Thread t2 = new Thread( b2);

        t1.start();
       // try{Thread.sleep(100);}catch (Exception e){}
        t2.start();
    }
}

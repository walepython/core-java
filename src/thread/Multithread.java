package thread;


class Demo1 extends Thread{

    public void run(){
        for(int i=1; i <=20; i++){
            System.out.println("hellloo");
            //Thread.sleep(1000);
            try{ Thread.sleep(1000);} catch (Exception e){}
        }
    }
}


class Demo2 extends Thread{

    public void run(){
        for(int i=1; i <=20; i++){
            System.out.println("hiiiii");
            // Two ways to handle the exception
            //Thread.sleep(1000);
            try{ Thread.sleep(1000);} catch (Exception e){}
        }
    }
}
public class Multithread {

    public static void main(String[] args) {

        Demo1 d1 = new Demo1();
        Demo2 d2 = new Demo2();

        d1.start();
        try{ Thread.sleep(100);} catch (Exception e){}
        d2.start();

        // Note: when you are calling a start method from the Thread class, then it is a must to have
        // a run method inside the child class.
    }
}

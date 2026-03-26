package thread;

import java.util.concurrent.atomic.AtomicInteger;

class Track{
    int c;

    public synchronized void add(){  // synchronize word is use for a method if
        // we dont want the method to be call by multiple thread
        c++;
        //System.out.println(c);
    }
}
public class RunnableWithLambda2 {

    public static void main(String[] args) throws InterruptedException {

        Track t = new Track();

        Thread t1 = new Thread(new Runnable() {

            public void run() {

                for(int i=1;i<100;i++){
                    t.add();
                    try{ Thread.sleep(50);}catch (Exception e){}
                }

            }
        });

        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {

                for(int i=1;i<100;i++){
                    t.add();
                    try{ Thread.sleep(50);}catch (Exception e){}
                }

            }
        });

        t1.start();
        try{Thread.sleep(100);}catch (Exception e){}
        t2.start();

        t1.join();
        t2.join();

        System.out.println(t.c);

        //note: when we use synchronized key ward with a method, multiple Threads we not be able to call
        //that method at the same time.
    }
}

package thread;


public class RunningWithLambda1 {

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread( ()->{

            for(int i=1;i<=5;i++){
                System.out.println("helloooo");
                try{ Thread.sleep(1000);}catch (Exception e){}
            }
        });

        Thread t2 = new Thread( ()->{

            for(int i=1;i<=5;i++){
                System.out.println("helloooo");
                try{ Thread.sleep(1000);}catch (Exception e){}
            }
        });

        t1.start();
        try{Thread.sleep(100);}catch (Exception e){}
        t2.start();

        System.out.println(t1.isAlive());

        // Note: join method we allow main thread to hold on till the two threads complete their execution

        t1.join();
        t2.join();

        System.out.println("Good bye");
        System.out.println(t1.isAlive());

        // to check the name of thread.

        // to set the name of thread, we can do it in two ways.

        t1.setName("My first thread");

        System.out.println(t1.getName());
        System.out.println(t2.getName());
    }
}

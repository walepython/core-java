package thread;

public class RunnableWithLambda {

    public static void main(String[] args) {

        // creating runnable object separately

      /*  Runnable d1 = () ->{
            for(int i=1; i <=20; i++){
                System.out.println("hellooo");
                // Two ways to handle the exception
                //Thread.sleep(1000);
                try{ Thread.sleep(1000);} catch (Exception e){}
            }
        };

        Runnable d2 = () ->{
            for(int i=1; i <=20; i++){
                System.out.println("hiiiiii");
                // Two ways to handle the exception
                //Thread.sleep(1000);
                try{ Thread.sleep(1000);} catch (Exception e){}
            }
        };

        Thread t1 = new Thread(d1);
        Thread t2 = new Thread(d2);
        */

        // OR

        // passing the runnable object directly

        Thread t1 = new Thread( () -> {
            for(int i=1; i <=5; i++){
                System.out.println("hellooo");
                try{ Thread.sleep(1000);} catch (Exception e){}
            }
        });

        Thread t2 = new Thread( () -> {
            for(int i=1; i <=5; i++){
                System.out.println("hiiii");
                try{ Thread.sleep(1000);} catch (Exception e){}
            }
        });

        t1.start();
        try{Thread.sleep(100);}catch (Exception e){}
        t2.start();

    }
}

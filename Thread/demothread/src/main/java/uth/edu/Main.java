package uth.edu;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        // MyThread myThread = new MyThread();

        // myThread.run();


        Thread thread= new Thread(new MyRunnable());
        thread.start();


        Counter counter = new Counter();
        Thread t1 = new Thread(()->{

            for(int i = 0; i <= 10 ; i++)
            {
                counter.increment();
            }
        });

        Thread t2 = new Thread(()->{

            for(int i = 0; i <= 10 ; i++)
            {
                counter.increment();
            }
        });


        t1.start();
        t2.start();

        try{
            t1.join(); // cho t1 xong
            t2.join();
        }catch(InterruptedException e){
            e.printStackTrace();

        }
        System.out.println(counter.getCount());
        // t1.setPriority(thread.MAX_PRIORITY);
        // t2.setPriority(thread.MIN_PRIORITY);



        
    }
}
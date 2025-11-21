package uth.edu;

public class MyThread extends Thread {

    public void run()
    {
        System.out.println("my thread is running");
        for(int i=6;i <= 12 ;i++)
        {
            try {
                Thread.sleep(2000); // cu 2 giay
                System.out.println(i);
                
            } catch (RuntimeException e) {
                // TODO: handle exception
                throw new RuntimeException(e);

            }catch (InterruptedException e)
            {
                throw new RuntimeException(e);
            }
            
        }
    }

}


// cach 2
class MyRunnable implements Runnable{

        @Override
        public void run() {

            for(int i = 0; i<= 5 ; i++)
            {
                  System.out.println("my thread is running" + i);

            }
            
        }
        
    }


    // Funcion dem
class Counter {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    // Nên đồng bộ khi đọc để nhất quán bộ nhớ
    public synchronized int getCount() {
        return count;
    }
}
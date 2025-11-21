package thienvan.edu;

import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        // MyThread t = new MyThread();
        // t.start();
       
        int n = 100;
        int[] nums = new int[n];
        Random rand = new Random();

        for (int i = 0; i < n; i++) {
            nums[i] = rand.nextInt(100);
            System.out.println(nums[i]);
        }

        Thread thread1 = new Thread(() -> {
            Arrays.sort(nums);
            System.out.println("Thread 1 (Sort) đã sắp xếp xong. " + Arrays.toString(nums));
        });

        Thread thread2 = new Thread(() -> {
            long sum = 0;
            for (int num : nums) {
                sum += num;
            }
            System.out.println("Tổng các số trong mảng là " + sum);
        }); // <-- cần có ");" ở đây

        Thread thread3 = new Thread(() -> {
            int k = 20;
            boolean found = false;
            for (int val : nums) {
                if (val == k) {
                    found = true;
                    System.out.println("TIM THAY GIA TRI K " + val);
                    break;
                }
            }
        
        });

       

   

         try{
            thread1.start();
            thread1.join(); // cho t1 xong

            thread3.start();  
            thread3.join(); 
            
            thread2.start();
            thread2.join();
            
        }catch(InterruptedException e){
            e.printStackTrace();

        }

       
    }
}

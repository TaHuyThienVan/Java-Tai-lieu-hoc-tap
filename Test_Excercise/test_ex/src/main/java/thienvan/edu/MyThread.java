package thienvan.edu;

import java.util.Arrays;
import java.util.Random;

public class MyThread extends Thread {

    int n = 100;
    int nums[] = new int[n];
    Random rand = new Random();

    @Override
    public void run() {
        this.MyRandom();
        this.ArraySort();
        this.SumArray();
        this.found();
        
    }

    public void MyRandom(){

        for(int i = 0; i < n ; i++)
    {
        nums[i] = rand.nextInt(100);
    }
        System.out.println("Da random mang ");

        

    }

    public void ArraySort(){
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));

    }

    public void SumArray()
    {
        long sum = 0;
        for(int num : nums)
        {
            sum +=num;

        }System.out.println("Tong gia tri trong mang la " + sum);
        

    }
    
    public void found()
    {
        int k = 20;
        boolean found = false;
        for(int num : nums)
        {
            if(num == k){
                found = true;
            } break;
            
            
        }


    }



    

    

    


    
}

package Adarsh.com.Thread;

import java.util.concurrent.TimeUnit;

public class CachedData {

    private volatile boolean flag = false;

    public void toggleFlag(){
        flag = !flag;
    }

    public boolean isReady(){
        return flag;
    }

    public static void main(String[] args){

        CachedData example = new CachedData();

        Thread writerThread = new Thread(() ->{
            try{
                TimeUnit.SECONDS.sleep(1);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
            example.toggleFlag();
            System.out.println("A. flag set to "  + example.isReady());
        });

        Thread readerThread = new Thread(() ->{
            while(!example.isReady()){
                // Busy-wait until flaf becomes true
            }
            System.out.println("B. flaf is  " +example.isReady());
        });

        writerThread.start();
        readerThread.start();
    }
}

package MultiThreading.locks.FairUnfairLock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class UnfairLockTesting {
    Lock unfairLock = new ReentrantLock(true);
    
    public void accessResource(){
     unfairLock.lock();
    try{
        System.out.println(Thread.currentThread().getName() + " locked");
        Thread.sleep(1000);

    }
    catch(InterruptedException e){
        Thread.currentThread().interrupt();
        System.out.println("Exeption is occured");
    }
    finally{
        System.out.println(Thread.currentThread().getName() + " unlocked");
        unfairLock.unlock();
    }
        
    }
}
public class TestFairLock {
  public static void main(String[] args) {
    
  
    UnfairLockTesting test = new UnfairLockTesting();
    Runnable r1 = new Runnable() {
       public void run(){
        test.accessResource();
       }
    };

    Thread t1  = new Thread(r1, "Thread 1");
    Thread t2  = new Thread(r1 , "Thread 2");
    Thread t3  = new Thread(r1 , "Thread 3");
  
    t1.start();
    t2.start();
    t3.start();

    }}

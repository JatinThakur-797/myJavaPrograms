package MultiThreading.locks.ReadWriteLock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
// import java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock;

class Counter{
    private int count ;
    
    ReadWriteLock lock = new ReentrantReadWriteLock();
    Lock readLock = lock.readLock();
    Lock writeLock = lock.writeLock();

    public void increment() throws InterruptedException{
        writeLock.lock();
        try{
            count++;
            Thread.sleep(30);
        }finally{
            writeLock.unlock();
        }
    }
    public int getCount(){
        readLock.lock();
        try{
            return count;
        }finally{
            readLock.unlock();;
        }
    }

}
public class TestReadWrite {
    public static void main(String[] args) {
        
    
    Counter counter = new Counter();
    Runnable readTask = new Runnable() {
        public void run() {
            for(int i = 0 ; i<10 ; i++){
             System.out.println(Thread.currentThread().getName() + " read " + counter.getCount() );
             
            }
        }
    };
    Runnable writeTask = new Runnable() {
        public void run() {
            for(int i = 0 ; i<10 ; i++){
             System.out.println(Thread.currentThread().getName() + " incremented" );
            try{ counter.increment();} catch(Exception e){}
            }
        }
    };
    

    Thread writerThread1 = new Thread(writeTask);
    Thread readerThread1 = new Thread(readTask);
    Thread readerThread2 = new Thread(readTask);
    try{    
    writerThread1.start();
        Thread.sleep(30);
    readerThread1.start();
    Thread.sleep(30);
    readerThread2.start();
    

    
    writerThread1.join();
    readerThread1.join();
    readerThread2.join();
    }
    catch(Exception e){
        System.out.println(e.getMessage());
    }

}
}

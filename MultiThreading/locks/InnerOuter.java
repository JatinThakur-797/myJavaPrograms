package MultiThreading.locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;



class Test{

    Lock lock = new ReentrantLock();
    void OuterMethod(){
        lock.lock();
        try{
            InnerMethod();
            System.out.println("OuterMethod");
        }
        finally{
            lock.unlock();
        }
    }
    void InnerMethod(){
        lock.lock();
        try{
         
            System.out.println("InnerMethod");
        }
        finally{
            lock.unlock();
            lock.unlock();
        }
    }
}
public class InnerOuter {
    public static void main(String[] args) {
        Test test = new Test();
        Runnable r1  = new Runnable() {
            public void run(){
                 test.OuterMethod();
            }
        };
       Thread t1 = new Thread(r1);
       t1.start();
       Thread t2 = new Thread(r1);
       t2.start();
    }
}

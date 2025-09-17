package MultiThreading.Synchronized;
class Counter {
     int count ;
    public synchronized void increment(){
        count++;
    }
    public int getCount(){
        return count;
    }
    
}
class Test  extends Thread{
    private Counter counter;
    public Test(Counter counter){
        this.counter = counter;

    }
    public void run(){
        for(int i = 0 ; i<1000 ; i++){
            
            counter.increment();
        }
    }
}
public class ThreadSynchronized {
   public static void main(String[] args) throws InterruptedException {
       Counter counter = new Counter();
       Thread t1 = new Test(counter);
       Thread t2 = new Test(counter);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(counter.getCount());
   }
   
}

package MultiThreading.MethodsOnMultithreading;


public class MyThread extends Thread {
    public MyThread(String name){
        super(name);
    }
   public void run(){
        System.out.println("Thread is running....");
        System.out.println();
        for(int i = 0 ; i<20 ; i++){
            System.out.println("hello " + Thread.currentThread().getName());
            try {Thread.sleep(1000);} catch (InterruptedException e) { e.printStackTrace();}

        }
     }
    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread("newThread");
        System.out.println(t1.getState());
        t1.start();
        System.out.println(t1.getState());
        Thread.sleep(200);
        System.out.println(t1.getState());
        t1.join();
        System.out.println(t1.getState());

    }
}

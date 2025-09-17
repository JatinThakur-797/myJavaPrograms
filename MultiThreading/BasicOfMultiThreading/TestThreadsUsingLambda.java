package MultiThreading.BasicOfMultiThreading;

public class TestThreadsUsingLambda {
    public static void main(String[] args) {
        Runnable R1 = new Runnable() {
            public void run() {
                for (int i = 0; i < 10; i++) {
                    System.out.println("hi");
                    try {
                        Thread.sleep(10);

                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        };
        Runnable R2 = ()-> 
            {
                for (int i = 0; i < 10; i++) {
                    System.out.println("hello");
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            };
        
        Thread t1 = new Thread(R1);
        Thread t2 = new Thread(R2); 
        t1.start();
        t2.start();
    }
}

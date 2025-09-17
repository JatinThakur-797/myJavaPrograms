package ExecutorsFramework;


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;



public class TestExecutors {
        public static void main(String[] args) throws InterruptedException {
            ExecutorService executor = Executors.newFixedThreadPool(2);
  
       
        List<Callable<Integer>> list = new ArrayList<>();
           
               list.add(() -> {
                   Thread.sleep(1000);
               System.out.println("Callable 1");
               return 1;
            });
            list.add(() -> {
                Thread.sleep(1000);
                System.out.println("Callable 2");
                return 2;
            });
            list.add(() -> {
                   Thread.sleep(1000);
                   System.out.println("Callable 3");
                   return 3;
                });

                list.add(() -> {
                   Thread.sleep(1000);
               System.out.println("Callable 4");
                return 4;
            });
          List<Future<Integer>> future = executor.invokeAll(list) ;
       
       
        
         for(Future<?> f1 : future){
          
             try {
                 System.out.println(f1.get());
             } catch (InterruptedException | ExecutionException e) {
                 // TODO Auto-generated catch block
                 e.printStackTrace();
             }
         }
            try {
               Integer i = executor.invokeAny(list);
               System.out.println(i);
               
            } catch (Exception e) {
              System.out.println("Exception occurred: " + e);
            }
            System.out.println("Hello from main thread");
        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);
        System.out.println("Main thread end");
    }
}

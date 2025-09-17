package MultiThreading.Executors;

class Factorial{
    int  getFactorial(int n){
        int result = 1;
        for(int i = 1 ; i<n ; i++){
            
            result*=i;
            System.out.println(result);
        }
        return result;
    }
}
class myThread implements Runnable{
    Factorial f;
    public myThread(Factorial f){
        this.f= f;
    }
    @Override
    public void run() {

        
        f.getFactorial(10);
    }
}
public class TestExecutors {
    public static void main(String[] args) {
        
        Factorial f = new Factorial();
        myThread r1 = new myThread(f);
        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r1);
        Thread t3 = new Thread(r1);
        t1.start();
        t2.start();
        t3.start();
       

    }
}

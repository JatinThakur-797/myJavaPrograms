package MultiThreading.locks;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class BankAccount {
    private double balance = 100;
    Lock lock = new ReentrantLock();

    /**
     * @param amount
     */
    public void withdraw(double amount) {

        boolean isLocked = false;
        try {
            isLocked = lock.tryLock(1000, TimeUnit.MILLISECONDS);
            if (isLocked) {

                if (balance < amount) {
                    System.out.println("Insuficient balance :" + balance);
                } else {
                    System.out.println(
                            Thread.currentThread().getName() + " Enters " + Thread.currentThread().getPriority());
                    System.out.printf("Withdraw is proceding %f ....\n", amount);

                    Thread.sleep(3000);

                    balance -= amount;
                    System.out.printf("%s Withdraw success remaining balance : %f \n", Thread.currentThread().getName(),
                            balance);
                }
            } else {
                System.out.printf("%s Another process is proceding try again later!\n",
                        Thread.currentThread().getName());
            }
        } catch (Exception e) {

            System.out.println("\nException is occured.." + e);
        } finally {
            if (isLocked) {
                lock.unlock();

            }
        }
    }
}

public class TestLocks  {

    public static void main(String[] args) {
        BankAccount sbi = new BankAccount();
        Runnable task = new Runnable() {
            @Override
            public void run() {
                sbi.withdraw(50);
            }
        };
        Thread t1 = new Thread(task, "Jatin");
      
        Thread t2 = new Thread(task, "Mayank");

        t1.start();
        t2.start();
    }
}

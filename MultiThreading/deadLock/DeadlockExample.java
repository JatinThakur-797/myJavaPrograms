package MultiThreading.deadLock;
class A {
    synchronized void methodA(B b) {
        System.out.println(Thread.currentThread().getName() + " entered methodA");
        try { Thread.sleep(100); } catch (Exception e) {}
        System.out.println(Thread.currentThread().getName() + " trying to call B.last()");
        b.last();
    }

    synchronized void last() {
        System.out.println("Inside A.last()");
    }
}

class B {
    synchronized void methodB(A a) {
        System.out.println(Thread.currentThread().getName() + " entered methodB");
        try { Thread.sleep(100); } catch (Exception e) {}
        System.out.println(Thread.currentThread().getName() + " trying to call A.last()");
        a.last();
    }

    synchronized void last() {
        System.out.println("Inside B.last()");
    }
}

public class DeadlockExample implements Runnable {
    A a = new A();
    B b = new B();

    DeadlockExample() {
        Thread t = new Thread(this, "Main Thread");
        t.start();

        b.methodB(a); // Main thread holds lock on B and wants A
    }

    public void run() {
        a.methodA(b); // Child thread holds lock on A and wants B
    }

    public static void main(String[] args) {
        new DeadlockExample();
        System.out.println("Exit");
    }
}

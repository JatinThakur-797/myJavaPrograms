package MultiThreading.ThreadCommunication;

class Resource {
    private int data = 0;
    private boolean hasData = false;

    public synchronized void produce() {
        while (hasData) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
        data++;
        System.out.println("Produced: " + data);
        hasData = true;
        notify(); // Notify consumer
    }

    public synchronized void consume() {
        while (!hasData) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
        System.out.println("Consumed: " + data);
        hasData = false;
        notify(); // Notify producer
    }
}

class Producer implements Runnable {
    Resource resource;

    public Producer(Resource resource) {
        this.resource = resource;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            resource.produce();
        }
    }
}

class Consumer implements Runnable {
    Resource resource;

    public Consumer(Resource resource) {
        this.resource = resource;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            resource.consume();
        }
    }
}

public class TestThreadCommunication {
    public static void main(String[] args) {
        Resource resource = new Resource();
        Thread producerThread = new Thread(new Producer(resource));
        Thread consumerThread = new Thread(new Consumer(resource));

        producerThread.start();
        consumerThread.start();
    }
}

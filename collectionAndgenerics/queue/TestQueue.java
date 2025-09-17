package collectionAndgenerics.queue;

import java.util.LinkedList;
import java.util.Queue;

public class TestQueue {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(1);
        queue.add(2);
        queue.add(3);

        Run.print(queue);
        System.out.println(queue.peek());
        System.out.println(queue.poll());
        System.out.println(queue.element());
        System.out.println(queue.contains(2));
        System.out.println(queue.removeAll(queue));
        Run.print(queue);    
    }
  
}

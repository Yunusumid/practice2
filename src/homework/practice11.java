package homework;
import java.util.ArrayDeque;
public class practice11 {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        deque.addFirst(10);
        deque.addFirst(20);
        deque.addFirst(30);
        deque.addFirst(40);

        System.out.println("Queue: " + deque);
        System.out.println("Peek (look at front without removing): " + deque.peek());
        System.out.println("Queue after peek: " + deque);

        System.out.println("Polling all elements:");
        while (!deque.isEmpty()) {
            System.out.println("Polled: " + deque.poll());
        }

        System.out.println("Queue after polling all: " + deque);
    }
}




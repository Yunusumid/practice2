package homework;
import java.util.ArrayDeque;
public class practice16 {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        deque.add(43);
        deque.add(20);
        deque.add(54);
        deque.add(23);
        deque.add(50);

        System.out.println("Initial deque: " + deque);

        System.out.println("Using poll() (removes from front):");
        System.out.println("Polled: " + deque.poll());
        System.out.println("Deque: " + deque);

        System.out.println("Using pollLast() (removes from back):");
        System.out.println("Polled: " + deque.pollLast());
        System.out.println("Deque: " + deque);

        System.out.println("Using pollFirst() (removes from front):");
        System.out.println("Polled: " + deque.pollFirst());
        System.out.println("Deque: " + deque);

        System.out.println("Polling all remaining elements:");
        while (!deque.isEmpty()) {
            System.out.println("Polled: " + deque.poll());
        }

        System.out.println("Final deque: " + deque);
    }
}


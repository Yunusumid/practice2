package homework;
import java.util.ArrayDeque;
public class practice18 {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        System.out.println("Initial state:");
        System.out.println("Size: " + deque.size());
        System.out.println("isEmpty: " + deque.isEmpty());

        System.out.println("adding 10:");

        deque.add(10);
        System.out.println("Size: " + deque.size());
        System.out.println("isEmpty: " + deque.isEmpty());

        System.out.println("Adding 20 and 30:");

        deque.add(20);
        deque.add(30);
        System.out.println("Size: " + deque.size());
        System.out.println("isEmpty: " + deque.isEmpty());

        System.out.println("Removing one element:");
        deque.poll();
        System.out.println("Size: " + deque.size());
        System.out.println("isEmpty: " + deque.isEmpty());

        System.out.println("Removing all elements:");
        deque.poll();
        deque.poll();
        System.out.println("Size: " + deque.size());
        System.out.println("isEmpty: " + deque.isEmpty());
    }
}



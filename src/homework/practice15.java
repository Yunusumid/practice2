package homework;
import java.util.ArrayDeque;
public class practice15 {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        deque.add(10);
        deque.add(20);
        deque.add(30);
        deque.add(40);

        System.out.println("Deque: " + deque);

        System.out.println("Peek variants on  deque:");
        System.out.println("peek(): " + deque.peek());
        System.out.println("peekFirst(): " + deque.peekFirst());
        System.out.println("peekLast(): " + deque.peekLast());

        System.out.println("Deque after peeking: " + deque);

        ArrayDeque<Integer> emptyDeque = new ArrayDeque<>();

        System.out.println("--- Testing on empty deque ---");
        System.out.println("Empty deque: " + emptyDeque);
        System.out.println("peek(): " + emptyDeque.peek());
        System.out.println("peekFirst(): " + emptyDeque.peekFirst());
        System.out.println("peekLast(): " + emptyDeque.peekLast());
    }
}


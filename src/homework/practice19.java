package homework;
import java.util.ArrayDeque;
public class practice19 {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        System.out.println("Filling deque:");
        deque.add(10);
        deque.add(34);
        deque.add(46);
        deque.add(23);
        deque.add(65);

        System.out.println("Deque: " + deque);
        System.out.println("Size: " + deque.size());
        System.out.println("isEmpty: " + deque.isEmpty());

        System.out.println("Calling clear method");
        deque.clear();

        System.out.println("After clear:");
        System.out.println("Deque: " + deque);
        System.out.println("Size: " + deque.size());
        System.out.println("isEmpty: " + deque.isEmpty());
        System.out.println("peek() returns: " + deque.peek());
    }
}


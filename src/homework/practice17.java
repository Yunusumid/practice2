package homework;
import java.util.ArrayDeque;
public class practice17 {
    public static void main(String[] args) {
        ArrayDeque<String> deque = new ArrayDeque<>();

        deque.add("a");
        deque.add("b");
        deque.add("c");
        deque.add("b");
        deque.add("a");

        System.out.println("Initial deque: " + deque);

        System.out.println("Removing first occurrence of 'b':");
        boolean removed1 = deque.removeFirstOccurrence("b");
        System.out.println("Removed: " + removed1);
        System.out.println("Deque: " + deque);

        System.out.println("Removing last occurrence of 'a':");
        boolean removed2 = deque.removeLastOccurrence("a");
        System.out.println("Removed: " + removed2);
        System.out.println("Deque: " + deque);

        System.out.println("Trying to remove 'z' (not in deque):");
        boolean removed3 = deque.removeFirstOccurrence("z");
        System.out.println("Removed: " + removed3);
        System.out.println("Deque: " + deque);
    }
}



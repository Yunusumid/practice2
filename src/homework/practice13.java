package homework;
import java.util.ArrayDeque;
public class practice13 {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        System.out.println("Adding to the back:");
        deque.addLast(10);
        deque.addLast(20);
        System.out.println("Deque: " + deque);

        System.out.println("Adding to the front:");
        deque.addFirst(5);
        deque.addFirst(1);
        System.out.println("Deque: " + deque);

        System.out.println("Adding more elements:");
        deque.addLast(30);
        deque.addFirst(0);
        System.out.println("Deque: " + deque);

        System.out.println("Iterating through deque:");
        for (Integer num : deque) {
            System.out.print(num + " ");
        }
    }
}


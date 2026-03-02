package homework;
import java.util.ArrayDeque;
public class practice14 {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        System.out.println("Using offerFirst and offerLast:");

        boolean result1 = deque.offerLast(10);
        System.out.println("offerLast(10) returned: " + result1);

        boolean result2 = deque.offerLast(20);
        System.out.println("offerLast(20) returned: " + result2);

        boolean result3 = deque.offerFirst(5);
        System.out.println("offerFirst(5) returned: " + result3);

        boolean result4 = deque.offerFirst(1);
        System.out.println("offerFirst(1) returned: " + result4);

        System.out.println("\nFinal deque: " + deque);
    }
}



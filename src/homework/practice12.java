package homework;
import java.util.ArrayDeque;
public class practice12 {
    public static void main(String[] args) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        System.out.println("Pushing numbers to stack:");
        stack.push(10);
        stack.push(34);
        stack.push(12);
        stack.push(40);
        stack.push(55);

        System.out.println("Stack: " + stack);

        System.out.println("Peek (look at top): " + stack.peek());
        System.out.println("Stack after peek: " + stack);

        System.out.println("Popping all elements:");
        while (!stack.isEmpty()) {
            System.out.println("Popped: " + stack.pop());
        }

        System.out.println("Stack after popping all: " + stack);
    }
}



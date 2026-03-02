package homework;
import java.util.Scanner;
import java.util.ArrayDeque;
public class practice20 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String word = scanner.nextLine().toLowerCase();

        ArrayDeque<Character> deque = new ArrayDeque<>();

        for (int i = 0; i < word.length(); i++) {
            deque.addLast(word.charAt(i));
        }

        boolean isPalindrome = true;

        while (deque.size() > 1) {
            char first = deque.pollFirst();
            char last = deque.pollLast();

            if (first != last) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println(" " + word + "  is a palindrome!");
        } else {
            System.out.println(" " + word + "  is NOT a palindrome.");
        }


    }
}



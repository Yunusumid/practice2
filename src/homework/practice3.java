package homework;

import java.util.HashSet;

public class practice3 {
    public static void main(String[] args) {
        HashSet<Integer> numbers = new HashSet<>();

        numbers.add(12);
        numbers.add(6);
        numbers.add(8);
        numbers.add(10);


        System.out.println(numbers.size());
        numbers.clear();
        System.out.println(numbers.isEmpty());
    }
}

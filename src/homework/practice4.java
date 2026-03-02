package homework;

import java.util.HashSet;

public class practice4 {
    public static void main(String[] args) {
        HashSet<String> names = new HashSet<>();

        names.add("Alex");
        names.add("Alice");
        names.add("Lucy");
        names.add("Jenny");
        names.add("Tom");

        names.remove("Tom");

        System.out.println(names);
    }
}

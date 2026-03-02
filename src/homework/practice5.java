package homework;

import java.util.HashSet;

public class practice5 {
    public static void main(String[] args) {
        HashSet<Integer> Set1 = new HashSet<>();
        HashSet<Integer> Set2 = new HashSet<>();

        Set1.add(23);
        Set1.add(41);
        Set1.add(5);
        Set1.add(15);

        Set2.add(12);
        Set2.add(7);
        Set2.add(4);
        Set2.add(6);

        Set1.addAll(Set2);

        System.out.println(Set1);

    }
}
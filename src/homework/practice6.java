package homework;

import java.util.HashSet;

public class practice6 {
    public static void main(String[] args) {
        HashSet<Integer> SetA = new HashSet<>();
        HashSet<Integer> SetB = new HashSet<>();

        SetA.add(28);
        SetA.add(5);
        SetA.add(7);
        SetA.add(12);

        SetB.add(12);
        SetB.add(7);
        SetB.add(4);
        SetB.add(6);

        SetA.remove(7);
        SetA.remove(12);

        System.out.println(SetA);
    }
}

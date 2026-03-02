package homework;

import java.util.HashSet;

public class practice9 {
    public static void main(String[] args) {
        HashSet<Integer> SetA = new HashSet<>();
        HashSet<Integer> SetB = new HashSet<>();

        SetA.add(45);
        SetA.add(32);
        SetA.add(9);
        SetA.add(18);

        SetB.add(43);
        SetB.add(8);
        SetB.add(9);
        SetB.add(18);



        System.out.println("Is set A contains all " + SetA.containsAll(SetB));
    }
}

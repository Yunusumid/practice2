package homework;

import java.util.HashSet;

public class practice7 {
    public static void main(String[] args) {
        HashSet<Integer> SetX = new HashSet<>();
        HashSet<Integer> SetY = new HashSet<>();

        SetX.add(34);
        SetX.add(15);
        SetX.add(7);
        SetX.add(4);

        SetY.add(18);
        SetY.add(7);
        SetY.add(4);
        SetY.add(6);

        SetX.retainAll(SetY);

        System.out.println(SetX);
    }
}

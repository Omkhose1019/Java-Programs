import java.util.*;

public class Quiz_8 {
    public static void main(String[] args) {
         ArrayList<Integer> i = new ArrayList<>(5);

        i.add(9);
        i.add(2);
        i.add(8);
        i.add(-2);
        i.add(0);

        System.out.println("Before Sort" + i);
        Collections.sort(i);        // for ascending
        // Collections.sort(i,(a, b) -> b - a);     // for descending but Above Integer should mentioned
        System.out.println("After Sort" + i);
    }
}

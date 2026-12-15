import java.util.*;

public class ArrayListDemo1 {
    public static void main(String[] args) {
        ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));
        ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(20, 30, 40));

        // Compare list2 with elements from index 1 to 4 in list1
        // boolean result = list1.equalsRange(list2, 1, 4);
        boolean result = list1.subList(1, 4).equals(list2);

        System.out.println("List1: " + list1);
        System.out.println("List2: " + list2);
        System.out.println("equalsRange(1,4): " + result);
    }
}

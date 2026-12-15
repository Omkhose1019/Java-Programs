import java.util.*;
public class Quiz_21 {
    public static void main(String[] args) {
        
        LinkedList ls = new LinkedList();

        ls.add("One");
        ls.add("Two");
        ls.add("Three");
        ls.add(9);
        ls.add("Two");

        ls.add(8);
        ls.add(20.5f);

        // System.out.println(ls.remove());
        // if no parameter for remove method it deletes first and returns

        System.out.println(ls.removeFirstOccurrence("Two"));// return value boolean
        System.out.println(ls.removeLastOccurrence("Two"));// return value boolean

        System.out.println(ls.size());

    }
}

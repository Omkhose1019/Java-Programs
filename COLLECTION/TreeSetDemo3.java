import java.util.*;
public class TreeSetDemo3 {
    public static void main(String[] args) {
        SortedSet s = new TreeSet();

        s.add("om");
        s.add(10);
        s.add("adi");
        s.add(20);

        System.out.println(s);
    }
}
        // Exception in thread "main" java.lang.ClassCastException: 
        // class java.lang.String cannot be cast to class java.lang.Integer
        
        // TreeSet cannot hold heterogeneous types (unless you provide a custom Comparator that knows how to compare them).
        // HashSet does not have this problem because it uses hashCode() instead of ordering.
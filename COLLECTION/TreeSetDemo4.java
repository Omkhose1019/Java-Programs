import java.util.*;
public class TreeSetDemo4 {
    public static void main(String[] args) {
        
        TreeSet t = new TreeSet();
        
        t.add("Khose");         // 
        t.add("Adinath");
        t.add("Om");
        t.add("Amit");

        System.out.println(t);
        System.out.println(t.descendingSet());
        // here is descending method but this method is not permitted by companies to use
        // instead of we can use comparable interface

    }
}

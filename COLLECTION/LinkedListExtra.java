// Even though LinkedList is node-based, 
// it still supports index operations because it implements List.

import java.util.*;
public class LinkedListExtra {
    public static void main(String[] args) {
        
        LinkedList<Integer> ls = new LinkedList<Integer>();

        ls.addFirst(11);
        ls.add(10);
        ls.add(20);
        ls.add(30);
        ls.add(40);
        ls.add(50);
         
        System.out.println(ls);

        ls.add(3,45);
        System.out.println(ls);

    }
}

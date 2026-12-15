import java.util.*;
public class ListMethods {
    public static void main(String[] args) {
        
        List L = new ArrayList();

        // add(); method
        L.add(10);
        L.add(20);
        L.add(30);
        L.add("Khose");
        L.add("Om");
        L.add(5,"Aishwarya");

        System.out.println(L);

        // boolean contains();
        System.out.println(L.contains("Adinath"));

        // Unique List methods
        // int get(int index);
        System.out.println(L.get(4)); // 4th index la kon tyala return karto

        // void add(int index , E element)
        L.add(3,"Amit");
        System.out.println(L);

        // boolean adAll(int index, Collection<? extends > c)
        List ll = new ArrayList<>();
        ll.add(100);
        ll.add(200);
        ll.add(300);

        L.addAll(3,ll);
        System.out.println(L);

        // E get(int index)   tisarya index la konay to print krto
        System.out.println(L.get(3));

        // E set(int index , E element)
        // Replaces element at index with element. 
        // Returns the old element.
        System.out.println(L.set(0, 500));
        System.out.println(L);

        // E remove(int index)
        System.out.println(L.remove(0));
        System.out.println(L);

        // int indexOf(Object o)
        // Returns the index of the first occurrence of o,
        // or -1 if not found.

        System.out.println(L.indexOf(300));
        System.out.println(L.indexOf(450)); // returns -1 because no 450 in the list

        // int lastIndexOf(Object o)
        // Returns the index of the last occurrence of o,
        //  or -1 if not found.

        
    }
}

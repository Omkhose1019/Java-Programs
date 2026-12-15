// Iterator     -> Universal
// ListIterator -> List
// Enumaration  -> Vector(Stack)

// 1. Enumaration  -> Enumaration only works on legacy classes ( classes in 1.0 version)
 
import java.util.*;
public class CursorDemo {
    public static void main(String[] args) {
        Vector v = new Vector<>();

        v.add(10); 
        v.add(20);
        v.add(30);
        v.add(40);
        v.add(50);
        v.add("null");

        System.out.println(v);

        Enumeration cursor = v.elements();
        //  It returns an Enumeration object that allows you to traverse
        //  the elements of the Vector one by one (read-only).
        System.out.println(cursor.nextElement());   // first element 10
        while (cursor.hasMoreElements()) {
            System.out.println(cursor.nextElement());    
        }

        // 2. Iterator

        Iterator itr = v.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }

        // 3. ListIterator

        ListIterator lit = v.listIterator();
        while (lit.hasNext()) {
            System.out.println(lit.next());
        }

        while (lit.hasPrevious()) {
            System.out.println(lit.previous());
        }

    }
}

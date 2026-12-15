import java.util.*;

public class ArrayListDemo extends ArrayList {
    public static void main(String[] args) {
        
        ArrayListDemo l = new ArrayListDemo();
        // for protected method
        //nAccessible in subclass ✅
        // But only on the subclass type, not on a superclass instance if you’re outside the package.

        l.add("aishwarya");
        l.add("om");
        l.add("Adinath");
        l.add("Amit");

        l.addFirst("FCB");
        l.addLast("Foot");
        System.out.println(l);

        // Unique methods in ArrayList()
        
        // void ensureCapacity(int minCapacity)
        l.ensureCapacity(50);   // now capacity is 50

        // void trimToSize()
        // Trims the internal array’s capacity 
        // to match the current number of elements
        l.trimToSize();

        // Object clone()
        // Creates a shallow copy of the ArrayList.
        
        ArrayList new_l = (ArrayList) l.clone();
        // no need to write new because you are copying object not creating new object
        
        // java will create a new ArrayList object, containing the same elements (references) as l, and return it.
        // 👉 But note:
        // clone() method is defined in ArrayList like this:
        // public Object clone()
        // It returns Object, not ArrayList.
        // 🧠 Step 2: Casting (ArrayList)
        // Since clone() returns Object, you need to typecast it back to ArrayList:
        // (ArrayList) l.clone()
        // This tells Java:
        // “I know this Object is actually an ArrayList. Treat it like one.”

        //   protected void removeRange(int, int);
       
        l.removeRange(2,4);
        System.out.println(l);
        
        // error: removeRange(int,int) has protected access in ArrayList
        // l.removeRange(2,4);
        //  ^ 
        // we have to extends ArrayList to solve error 

    }
}

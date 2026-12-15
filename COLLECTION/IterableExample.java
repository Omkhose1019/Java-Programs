import java.util.ArrayList;
import java.util.Iterator;
import java.util.Spliterator;

public class IterableExample {
    public static void main(String[] args) {
        // 1️⃣ Create a collection
        ArrayList<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");

        // 2️⃣ Using iterator directly
        System.out.println("Using Iterator:");
        Iterator<String> it = list.iterator(); // Iterable gives iterator
        while (it.hasNext()) {                // Iterator method
            System.out.println(it.next());    // Iterator method
        }

        // 3️⃣ Using for-each loop (internally uses iterator)
        System.out.println("\nUsing for-each loop:");
        for (String s : list) {
            System.out.println(s);
        }

        // 4️⃣ Using spliterator (default method in Iterable)
        System.out.println("\nUsing Spliterator:");
        Spliterator<String> split = list.spliterator(); // Iterable method
        split.forEachRemaining(System.out::println);   // Iterate remaining elements
    }
}

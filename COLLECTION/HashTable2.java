import java.util.HashMap;
import java.util.Hashtable;
public class HashTable2 {
    public static void main(String[] args) {
        
        // HashMap Allows null keys and vlues
        HashMap hs = new HashMap();

        hs.put(null, "Apple");      // null key
        hs.put("Banana",null);      // null value

        System.out.println(hs);

        // Hashtable dont allow null keys and values

        Hashtable ht = new Hashtable<>();

        ht.put(null, "Apple");
        ht.put("Banana", null);

        System.out.println(ht);
       
        // Exception in thread "main" java.lang.NullPointerException:
        // Cannot invoke "Object.hashCode()" because "key" is null
    }
}

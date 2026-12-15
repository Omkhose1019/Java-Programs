
import java.util.*;
public class IdentityHashMap1 {
    public static void main(String[] args) {
        
        IdentityHashMap hm = new IdentityHashMap<>();

        hm.put(new Integer(10),"OM");
        hm.put(new Integer(10),"OM");
        hm.put(new Integer(10),"OM");
        hm.put(new Integer(10),"OM");

//        IdentityHashcode only checks reference if reference is diffrent unique key is valid

        System.out.println(hm);


    }
}

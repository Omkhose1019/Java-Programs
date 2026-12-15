//  No Duplicate data allowed
//                       Set (I)
//                          |
//          ----------------------------------
//          |                                |
//     HashSet (C)                     SortedSet (I)
//          |                                |
//   LinkedHashSet (C)                NavigableSet (I)
//                                           |
//                                        TreeSet (C)


// 1. HashSet -> only unique value will takes

import java.util.*;
public class SetDemo {
    public static void main(String[] args) {
        
        HashSet hs = new HashSet();
       
        hs.add(30);
        hs.add(40);
        hs.add(20);
        hs.add(10);
        hs.add(50);
        hs.add(40);
        hs.add(20);
        hs.add(40);

        System.out.println(hs);    // [50, 20, 40, 10, 30]

        HashSet hs1 = new HashSet();
        hs1.add("OM ");
        hs1.add("OM ");
        hs1.add("OM ");
        hs1.add(new String("OM "));  // same

        System.out.println(hs1);

    }
}
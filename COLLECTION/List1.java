// If you want to take Duplicate data from server use -> List 

import java.util.*;
public class List1 {
    public static void main(String[] args) {
        
       List L = new ArrayList();  // default initial capacity is 10 
       // List L = new ArrayList(100);  // here initial capacity is 100

       
       L.add(10);
       L.add(30);
       L.add(40);
       L.add(50);
       L.add(10);  // duplicate element

       System.out.println(L);
       System.out.println(L.size());

       L.add(3,30);     
       L.add(3,40);

       System.out.println(L);
    }
}

    // [10, 20, 30, 40, 50, 10]
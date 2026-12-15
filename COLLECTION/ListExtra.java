// boolean addAll(int index, Collection<? extends E> c)
// follwing code shows what is "Collection<? extends E> c"
// integer and double are siblings here parent madhe child add kr nhitr same teri asav

import java.util.*;
public class ListExtra {
    public static void main(String[] args) {
        
        List<Integer> ll = new ArrayList<Integer>();

        // ll.add("Om");
        // now we can not add other than integer because you specified before like <Integer>

        ll.add(10);
        ll.add(20);
        ll.add(30);
        ll.add(40);
        ll.add(50);

        System.out.println(ll);

        List<Double> ll2 =  new ArrayList<Double>();

        ll2.add(10.5);
        ll2.add(20.5);
        ll2.add(30.5);
        ll2.add(40.5);
        ll2.add(50.5);

        System.out.println(ll.addAll(ll2));
        System.out.println(ll);
    }
}

//  error: incompatible types: List<Double> cannot be converted to Collection<? extends Integer>
//          System.out.println(ll.addAll(ll2));
//                                       ^

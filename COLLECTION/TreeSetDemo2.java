// TreeSet is used for sorting data

import java.util.*;

public class TreeSetDemo2 {
    public static void main(String[] args) {
        
        TreeSet ss = new TreeSet();
        
        // if we have to print in ascending order 
        ss.add(10);
        ss.add(50);
        ss.add(20);
        ss.add(40);
        ss.add(30);

        System.out.println(ss);

        ss.add(10);
        ss.add(50);
        ss.add(20);
        ss.add(40);
        ss.add(30);

        System.out.println(ss);
        // System.out.println(ss.descendingSet()); this is bad solution for reversing 
       
        // if you want to print in descending order use comparable interface
        
    }
}

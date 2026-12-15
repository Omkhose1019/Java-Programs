// String and Integer never comparable
import java.util.*;
class SortingClass implements Comparable<SortingClass>{

    Object obj;
    SortingClass(Object obj) {
        this.obj = obj;
    }

    public int compareTo(SortingClass obj1){
         return obj.compareTo(obj1);
        //return obj.compareTo(obj1.obj);
        
    }
}

public class TreeSetDemo5 {
    public static void main(String[] args) {
        
        TreeSet t = new TreeSet();

        t.add(new SortingClass("om"));  // here SortingClass should implements comparable
        t.add(new SortingClass(10));
        t.add(new SortingClass("adi"));
        t.add(new SortingClass(20));


    }
}

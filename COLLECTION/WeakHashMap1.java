import java.util.*;
class User {

    int num;
    String value;

    User(int num, String value){
        this.num = num;
        this.value = value;
    }
    public String toString() {
        return value;
    };
}
public class WeakHashMap1 {
    public static void main(String[] args) {
        

        // Concept : HashMap Dominates Garbage Collector
        HashMap map = new HashMap<>();

        User obj1 = new User(10, "Ten");
        User obj2 = new User(20, "Twenty");
        User obj3 = new User(30, "Thirty");
        User obj4 = new User(40, "Fourty");

        map.put(obj1,"VAlue 1");
        map.put(obj2,"Value 2");
        map.put(obj3,"VAlue 3");
        map.put(obj4,"VAlue 4");

        obj2 = null ;
        obj4 = null ;
        System.out.println("Before GC :" + map);
        System.gc();
        System.out.println("After Gc :" + map);


        // Garbage Collector Dominate WeakHashMap

        WeakHashMap mk = new WeakHashMap<>();

        User obj5 = new User(10, "Ten");
        User obj6 = new User(20, "Twenty");
        User obj7 = new User(30, "Thirty");
        User obj8 = new User(40, "Fourty");

        mk.put(obj5,"");
        mk.put(obj6,"");
        mk.put(obj7,"");
        mk.put(obj8,"");


        obj6 = null;
        obj8 = null;

        System.out.println("Before GC :" + mk);
        System.gc();
        System.out.println("After Gc :" + mk);
        
    }
}

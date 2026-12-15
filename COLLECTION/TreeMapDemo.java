import java.util.*;
public class TreeMapDemo {
    public static void main(String[] args) {
        
        Map<Integer, String> map = new TreeMap<>();

        map.put(10, "Ten");
        map.put(40, "Fourty");
        map.put(20, "Twenty");
        map.put(30, "Thirty");

        System.out.println(map);
    }
}

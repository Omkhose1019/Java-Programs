import java.util.*;
public class MapMetjods {
    public static void main(String[] args) {
        
        Map<String,String> map = new HashMap<>();

        map.put("C", "Google");
        map.put("A", "Microsoft");
        map.put("B", "Apple");
        map.put("D", "Amazon");

        System.out.println(map.put("Z","OM"));
        System.out.println(map.containsKey("d"));
        System.out.println(map.keySet());
        Map map2 = new HashMap<>();

        map2.put("C", "Google");
        map2.put("A", "Microsoft");
        map2.put("B", "Apple");
        map2.put("D", "Amazon");
        System.out.println(map2.values());
        System.out.println(map2.entrySet());    // [A=Microsoft, B=Apple, C=Google, D=Amazon]
       // System.out.println(map.equals(map2));

        map2.putAll(map);            
        System.out.println(map2);
        
    }
}

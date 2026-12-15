import java.util.HashSet;

public class Quiz_26 {
    public static void main(String[] args) {
        
        HashSet<Integer> hs = new HashSet<>(5);

        hs.add(100);
        hs.add(99);
        hs.add(98);
        hs.add(97);
        hs.add(96);
        
        // System.out.println(hs.size());
        // hs.clear();

        hs.remove(99);
        //System.out.println(hs.remove(99));  // false , not a exception

        System.out.println(hs);
    }
}

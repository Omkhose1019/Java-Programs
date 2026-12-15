import java.util.*;

public class SetDemo1 {
    public static void main(String[] args) {
        
        HashSet hs = new LinkedHashSet<>();
        
        boolean x= hs.add(10);
        boolean t= hs.add(10);
        hs.add(30);
        hs.add(40);
        hs.add(50);

        System.out.println(x);
        System.out.println(t);
        System.out.println(hs);

        boolean c = hs.remove(25);
        System.out.println(c);
        boolean g = hs.remove(30);
        System.out.println(g);
        System.out.println(hs);
    }
}

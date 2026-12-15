import java.util.NavigableSet;
import java.util.TreeSet;
public class NavigableSetMethods {
    public static void main(String[] args) {
        
        NavigableSet nv = new TreeSet<>();

        nv.add(30);
        nv.add(40);
        nv.add(20);
        nv.add(10);
        nv.add(50);
        nv.add(70);
        nv.add(60);

        System.out.println(nv);

        // lower
        System.out.println(nv.lower(40));       // 30 , this method ( return < nv.lower() )
        System.out.println(nv.lower(45));
        // floor()
        System.out.println(nv.floor(40));       // 40 , this method ( return <= nv.lower() )
        System.out.println(nv.floor(45));

        // ceiling()
        System.out.println(nv.ceiling(55));    // return >= nv.ceiling(50)

        // higher()
        System.out.println(nv.higher(55));     // return > nv.higher(50)
    }
}

import java.util.HashSet;
import java.util.Iterator;

public class Quiz_33 {
    public static void main(String[] args) {
        
        HashSet hs = new HashSet<>(5);

        hs.add(100);
        hs.add(99);
        hs.add(98);
        hs.add(97);
        hs.add(96);

        HashSet set = new HashSet<>(hs.size());

        set = (HashSet)hs.clone();
        hs.clear();
        Iterator itr = set.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
    }
}

import java.util.Iterator;
import java.util.NavigableSet;
import java.util.TreeSet;

public class Quiz_42 {
    public static void main(String[] args) {
        
        TreeSet<Integer>set = new TreeSet();

        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);
        set.add(50);
        set.add(60);
        set.add(70);
        set.add(80);
        set.add(90);
        set.add(100);

        TreeSet<Integer> headSet = new TreeSet<>();
        headSet = (TreeSet<Integer>)set.headSet(60);
        Iterator<Integer>itr = headSet.iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}

import java.util.Iterator;
import java.util.TreeSet;

public class Quiz_40 {
    public static void main(String[] args) {
        
        TreeSet<Integer>set = new TreeSet();

        set.add(100);
        set.add(90);
        set.add(108);
        set.add(160);
        set.add(96);
        set.add(50);
        set.add(-98);

        Iterator<Integer>itr = set.descendingIterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}

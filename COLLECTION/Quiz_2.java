import java.util.Iterator;
import java.util.NavigableSet;
import java.util.TreeSet;

public class Quiz_2 {
    public static void main(String[] args) {
        
        NavigableSet<String> list = new TreeSet<>();

        list.add("Core2Web");
        list.add("Biencaps");
        list.add("Incubators");

        Iterator<String> itr = list.iterator();

        while(itr.hasNext()){
            System.out.println(itr.next());
        }
    }
}

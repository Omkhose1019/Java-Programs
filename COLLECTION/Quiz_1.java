import java.util.HashSet;
import java.util.LinkedList;

public class Quiz_1 {
    public static void main(String[] args) {
        
        LinkedList<String> list = new LinkedList<>();
       
        list.add("Good");
        list.add("Better");
        list.add("Nice");

        System.out.println("List::" + list);

        HashSet<String>set = new HashSet<>(list);
        System.out.println("HashSet::" +set);
        
    }
}

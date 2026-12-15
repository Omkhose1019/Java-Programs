
import java.util.*;
public class Quiz_22 {
    public static void main(String[] args) {
        
        LinkedList<Character>list = new LinkedList<Character>();

        String str = "C2W";

        list.add(str.charAt(0));
        list.add(str.charAt(1));
        list.add(str.charAt(2));

        System.out.println(list);
        Object []arr = list.toArray();
        // toArray() method returns Object[]

        for(Object obj : arr){
            System.out.println(obj);
        }
    }
}

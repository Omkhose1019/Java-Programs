import java.util.Iterator;
import java.util.LinkedList;

public class Quiz_19 {
    public static void main(String[] args) {
        
        LinkedList<String>list = new LinkedList<>();

        list.add("Africa");
        list.add("USA");
        //list.add("Germany");
        //list.add("Italy");
        //list.add("Russia");
        list.add("Ukrain");

        // E element() returns first element  if no element there throws noElementException
        System.out.println(list.element());

        Iterator<String>itr = list.iterator();

        while(itr.hasNext()){
            System.out.println(itr.next());
         
            //System.out.println(itr.element());
            // error But the Iterator interface in Java does not have an element() method.
        }
        System.out.println(list.element());
    }
}

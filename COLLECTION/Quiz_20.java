import java.util.LinkedList;

public class Quiz_20 {
    public static void main(String[] args) {
        
        LinkedList<Integer>list = new LinkedList<>();

        list.add(100);
        list.add(1);
        list.add(100);

        // System.out.println(list.offerLast(200));
        list.offerLast(200);
        // boolean offerLast(E e)
        // Adds the specified element at the end of the deque.
        // Returns true if the element was added successfully

        System.out.println(list.peek());

    }
}

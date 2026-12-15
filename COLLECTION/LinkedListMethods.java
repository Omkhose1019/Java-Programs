import java.util.*;
public class LinkedListMethods {
    public static void main(String[] args) {
        
        LinkedList ll = new LinkedList();
        
        ll.add(10);
        ll.add(20);
        ll.add(30);
        ll.add(40);
        ll.add(50);

        System.out.println(ll);

        // LinkedList Methods
        // 1. E getFirst();
        System.out.println(ll.getFirst());
        // 2. E getLast()
        System.out.println(ll.getLast());
        // 3. E removeFirst()
        System.out.println(ll.removeFirst());
        System.out.println(ll.removeLast());
        System.out.println(ll);
        // 4. E peekFirt()
        // 5. E peekLast()
        System.out.println(ll.peek());      // return first element 
        System.out.println(ll.peekLast());  // return last element 
        // 6. E pollFirst()
        // 7. E pollLast()

        System.out.println(ll.pollFirst()); // return and delete first element 
        System.out.println(ll.pollLast());  // return and detlete last element

        System.out.println(ll);


        //  public E pop()
        //  In LinkedList, pop() → removes and returns the first element (head).
        //  Throws NoSuchElementException if empty

        //  public void push(E e)
        //  Inserts the element e at the front (head) of the list.
        //  It’s equivalent to addFirst(e).
        //  Doesn’t return anything (void).

    }
}

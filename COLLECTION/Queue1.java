import java.util.*;
public class Queue1 {
    public static void main(String[] args) {
        
        Queue<Integer> que = new LinkedList<>();
        
        /*que.offer(10);
        que.offer(30);
        que.offer(20);
        que.offer(40);
        que.offer(50);
*/
        System.out.println(que);    // []

        System.out.println(que.peek()); // null
        System.out.println(que.element()); // Exception : NoSuchElementException

        System.out.println(que.poll()); 
        System.out.println(que.element()); 
    }
}

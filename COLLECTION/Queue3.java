//  2. Deque (DubleEndedQueue)

import java.util.*;
public class Queue3 {
    public static void main(String[] args) {
        
        Deque que = new LinkedList<>();

        que.offer(10);
        que.offer(20);
        que.offer(30);
        que.offer(40);

        System.out.println(que);

        que.offerFirst(5);
        que.offerLast(50);

        que.pollFirst();
        que.pollLast();

        que.peekFirst();
        que.peekLast();
        System.out.println(que);
    }
}

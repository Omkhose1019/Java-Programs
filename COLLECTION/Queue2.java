// 1. PriorityQueue

import java.util.*;
public class Queue2 {
    public static void main(String[] args) {
        
        PriorityQueue<Object> pq = new PriorityQueue<>();

        String str = "null";
        // pq.offer(str);       // NUllPointerException

        pq.offer(10);
        pq.offer(30);
        pq.offer(50);
        pq.offer(40);
        pq.offer(20);

        System.out.println(pq);

        PriorityQueue<Object> pq1 = new PriorityQueue<>();

        pq1.offer(10);
        pq1.offer(20);
        pq1.offer(30);
        pq1.offer(40);
        pq1.offer(50);

        System.out.println(pq1);
    }
}

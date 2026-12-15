import java.util.concurrent.*;
public class Queue4 {
    public static void main(String[] args) throws InterruptedException {
        
        // BlockingQueue bq = new ArrayBlockingQueue();
        // error: no suitable constructor found for ArrayBlockingQueue(no arguments)

        BlockingQueue bq = new ArrayBlockingQueue(3);

        bq.put(10);
        bq.put(20);
        bq.put(30);
        bq.put(40);     // here thread is blocked due to size of queue is 3
        // error: unreported exception InterruptedException; must be caught or declared to be thrown
        // bq.put(10);
        //       ^

        System.out.println(bq);

    }
}

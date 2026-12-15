class Demo implements Runnable {
    public void run() {
        System.out.println(Thread.currentThread().getName());
    }
}
public class Quiz_21 {
    public static void main(String[] args) {
        Runnable demo = new Demo();
        Thread obj = new Thread(demo,"C2W");
        obj.start();

        // When using Runnable:
        // You don’t need super(str) because you’re not extending Thread. 
        // You directly pass the name to the Thread constructor.
    }
}

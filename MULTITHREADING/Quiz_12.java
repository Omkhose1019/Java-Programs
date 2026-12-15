class Demo extends Thread {
    public void run() {
        // System.out.println(Thread.currentThread().getName());
        System.out.println(getState());
    }
}
public class Quiz_12 {
    public static void main(String[] args) {
        
        Demo obj = new Demo();
        obj.start();
      //  obj.yield();
      //  System.out.println(Thread.currentThread().getName());
    }
}

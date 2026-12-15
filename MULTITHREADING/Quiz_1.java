class Demo extends Thread {
    public void run() {
        currentThread().setPriority(7);
        System.out.println(currentThread().getPriority());
    }
}
public class Quiz_1 {
    public static void main(String[] args) {
        
        Demo obj =new Demo();
        obj.start();

        Thread.currentThread().setPriority(2);
        System.out.println(Thread.currentThread().getPriority());
    }
}

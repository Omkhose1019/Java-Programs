// Revise this code 

class Demo extends Thread {
    Thread main = null;
    public void run() {
        System.out.println(currentThread().getName());
        System.out.println(main.getName());
    }
}
public class Quiz_6 {
    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.start();
        obj.main = Thread.currentThread();
        System.out.println(Thread.currentThread().getName());
    }
}

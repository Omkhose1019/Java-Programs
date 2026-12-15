class Demo extends Thread {
    public void run() {
        System.out.println(getName());
    }
}
public class Quiz_8 {
    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.start();
        System.out.println(Thread.currentThread().getName());
    }
}

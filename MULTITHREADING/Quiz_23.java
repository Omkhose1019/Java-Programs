class Demo extends Thread{
    public void run() {
        for(int i = 0;i<10;i++){
        System.out.println(getName());
        }
    }
}
public class Quiz_23 {
    public static void main(String[] args) throws InterruptedException {
        
        Thread t = new Demo();
        t.setPriority(10);
        t.start();
        for(int i = 0;i<10;i++) {
            System.out.println(Thread.currentThread().getName());
        }
    }
}

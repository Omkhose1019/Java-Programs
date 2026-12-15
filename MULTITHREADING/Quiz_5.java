class Demo extends Thread{
    void Fun() {
        System.out.println(Thread.currentThread().getName());
    }
}
public class Quiz_5 {
    public static void main(String[] args) {
        
        Demo obj = new Demo();
        obj.start();
        System.out.println(Thread.currentThread().getName());
        obj.Fun();
    }
}

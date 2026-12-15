import java.util.concurrent.*;
class ThreadPoolDemo implements Runnable{
    public void run(){
        System.out.println("Work Done");
    }
}
public class Quiz_17 {
    public static void main(String[] args) {
        ExecutorService esc = Executors.newFixedThreadPool(10);

        ThreadPoolDemo obj =new ThreadPoolDemo();
        esc.execute(obj);
    
    }
}

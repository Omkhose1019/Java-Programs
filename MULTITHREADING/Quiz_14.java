class ThreadDemo implements Runnable{
    public void run(){

    }
}
public class Quiz_14 {
    public static void main(String[] args) {
        
        System.out.println(Thread.currentThread().getState());

        Runnable demo = new ThreadDemo();
        Thread t = new Thread(demo);

        t.start();
    }
}

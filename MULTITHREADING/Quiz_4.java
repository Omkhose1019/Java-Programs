class ThreadDemo extends Thread {
    ThreadDemo(ThreadGroup tg){

    }
    public void run(){
        System.out.println(Thread.currentThread());
    }
}
public class Quiz_4 {
    public static void main(String[] args) {
        ThreadGroup tg = new ThreadGroup("C2W");

        ThreadDemo td = new ThreadDemo(tg);
        td.start();
    }
}

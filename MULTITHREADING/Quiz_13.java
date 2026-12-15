class ThreadDemo extends Thread{
    ThreadDemo(ThreadGroup tg,String str){
        super(tg,str);
    }
    public void run(){
        System.out.println(Thread.currentThread());
    }
}
public class Quiz_13 {
    public static void main(String[] args) {
        
        ThreadGroup tg = new ThreadGroup("C2W");

        ThreadDemo td1 = new ThreadDemo(tg,"JAVA");
        td1.start();
        ThreadDemo td2 = new ThreadDemo(tg,"JAVA");
        td2.start();
    }
}

class Demo extends Thread{
    Thread main = null;
    public void run() {
        System.out.println(Thread.currentThread().getName());
        System.out.println(main.getName());
    }
}
public class Quiz_19 {
    public static void main(String[] args) {
        
        Demo obj = new Demo();
        obj.start();

        // obj.main = currentThread();
        // obj.main = Thread.currentThread().getName();
        // correct option is

        obj.main = Thread.currentThread();
        System.out.println(Thread.currentThread().getName());
        
    }
}


// output :
//  main
//  thread-0
//  main

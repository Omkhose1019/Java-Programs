class Demo extends Thread{
    public void run(){
        System.out.println(toString());
    }
}
public class Quiz_2 {
    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.start();

        System.out.println(Thread.currentThread().toString());


        // # hi sagle jdk newer version madhe alay
            //  #3 → ID of main thread
            //  #26 → ID of child thread
            //  main / Thread-0 → thread names
            //  5 → priority
            //  main → thread group
    }
}

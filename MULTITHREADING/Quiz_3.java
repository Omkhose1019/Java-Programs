class Demo extends Thread {
    public void run(){

    }
}
public class Quiz_3 {
    public static void main(String[] args) {
        Demo obj1 = new Demo();
        obj1.start();
        Demo obj2 = new Demo();
        obj2.start();
        Demo obj3 = new Demo();
        obj3.start();

        System.out.println(Thread.activeCount());

    }
}

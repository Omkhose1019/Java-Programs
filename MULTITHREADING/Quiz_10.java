class Demo extends Thread {
    public void run() {
        System.out.println(MIN_PRIORITY);
        System.out.println(NORM_PRIORITY);
        System.out.println(MAX_PRIORITY);
    }
}
public class Quiz_10 {
    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.start();

    }
}


// Priority is always between 1 to 10 
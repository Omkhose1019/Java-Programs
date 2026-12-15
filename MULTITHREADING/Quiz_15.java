class Demo extends Thread {
    public void run(){
        System.out.println(isAlive());
    }
}
public class Quiz_15 {
    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.start();
    }
}
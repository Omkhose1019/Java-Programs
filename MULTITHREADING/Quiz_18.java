class Demo extends Thread{
    public void run() {
        System.out.println(Thread.currentThread().getName());
    }
}
public class Quiz_18 {
    public static void main(String[] args) {
        
        Quiz_18 obj =new Quiz_18();
        obj.call(new Demo());
    }
    void call(Demo obj){
        obj.start();
    }
}

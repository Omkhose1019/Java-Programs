class Demo extends Thread {
    public void run() {
        Work();

        // calling method should also throws Exception
        // error: unreported exception InterruptedException; must be caught or declared to be thrown
        // Work();
        //     ^
    }
    void Work() throws InterruptedException{
        for(int i = 0;i<=3;i++){
            System.out.println("DOing Work");
            sleep(2);
        }
    }
}
public class Quiz_20 {
    public static void main(String[] args) {
        
        Demo obj = new Demo();
        obj.start();
    }
}

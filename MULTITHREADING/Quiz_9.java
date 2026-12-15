class Demo extends Thread{
    public void run() {
        Work();
    }
    void Work() {
        for(int i =0 ;i<=3;i++){
            System.out.println("Doing Work");
            try{
                sleep(2);
            }catch(InterruptedException e){

            }
        }
    }
}
public class Quiz_9 {
    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.start();
    }
}

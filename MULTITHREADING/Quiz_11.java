class Demo extends Thread {
    Thread main = null;
    public void run() {
        try{
            main.join();
        }catch(InterruptedException ie){

        }
        for(int i = 0; i<=3;i++){
            System.out.println(getName());
        }
    }
}
public class Quiz_11 {
    public static void main(String[] args) {
        
        Demo obj = new Demo();
        obj.start();
        obj.main = Thread.currentThread();

        for(int i =0;i<=3;i++){

            System.out.println(Thread.currentThread().getName());
        }
    }
}
        //  Thread main = null;
        //  This is an instance variable of the Demo class.
        //  By default, when a Demo object is created, this reference points to null.
        //  Later, we’ll store the reference of the main thread here (so the child knows who the main thread is).

        //  obj.main = Thread.currentThread();
        //  Thread.currentThread() returns the currently executing thread.
        //  At that moment, the currently running thread is the main thread (since we are inside public static void main).
        //  So this line stores the reference of the main thread inside the child thread’s main variable.

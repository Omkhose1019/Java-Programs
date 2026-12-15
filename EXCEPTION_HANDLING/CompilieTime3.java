// interupted Exception

public class CompilieTime3 {
    public static void main(String[] args)throws InterruptedException {
        
        System.out.println("Start Main ");
        Thread.sleep(5000);
        System.out.println("End Main");     // this line will print after 5 second
    }
}

//unreported exception InterruptedException; must be caught or declared to be thrown
//      Thread.sleep(5000);
//                  ^
import java.util.concurrent.*;
import java.util.*;

class BankWork {
    void Withdraw() {

    }
}
class ThreadTask implements Runnable {
    int TotalCustomer;
    int Customer;
    ThreadTask() {

    }
    public void run() {
        TotalCustomer();

    }
    void TotalCustomer() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number Of Customer Do You Want :");
        TotalCustomer = sc.nextInt();
        System.out.println("Enter Every Customers Ammount :");
        for(int i = 1; i<=TotalCustomer;i++) {
           System.out.println("Customer "+ i + "=" ); 
           Customer = sc.nextInt();
        }
    }
}

public class Real_Time_Ex {
    public static void main(String[] args) {
        
        // creating ThreadPool
        ExecutorService threadPool = Executors.newFixedThreadPool(10);

        for(int i=0;i<10;i++){
            ThreadTask task = new ThreadTask();
            threadPool.execute(task);

        }
    }
}

class MyDaemon extends Thread {
    public void run() {
        for(int i = 0; i < 5; i++) {
            System.out.println("Daemon thread running...");
            try {
               // Thread.sleep(500);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

public class DaemonDemo {
    public static void main(String[] args) {
        MyDaemon t = new MyDaemon();
        t.setDaemon(true);  // mark as daemon thread
        t.start();

        System.out.println("Main thread ends...");
    }
}

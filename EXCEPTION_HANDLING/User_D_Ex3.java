// can we write throws keyword to constructor

public class User_D_Ex3 {

    User_D_Ex3() throws InterruptedException {

        System.out.println("IN CONSTRUCTOR ");
        Thread.sleep(3000);
        System.out.println("End Constructor ");
    }

    // Thread & InterruptedException belongs to lang package 

    public static void main(String[] args) throws InterruptedException {

        System.out.println("start main");
        User_D_Ex3 obj = new User_D_Ex3();
        Thread.sleep(3000);
        System.out.println("End Main");
    }
}

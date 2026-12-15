// can we write throws keyword for static block

public class User_D_Ex4 {

  /*  static throws InterruptedException {
        error: illegal start of type
    static throws InterruptedException {
    }*/

    public static void main(String[] args) throws InterruptedException {

        System.out.println("start main");
        User_D_Ex3 obj = new User_D_Ex3();
        Thread.sleep(3000);
        System.out.println("End Main");
    }
}

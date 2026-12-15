public class MainWala {
 
    int y = 10;

    MainWala(){

        System.out.println("Constructor");
        System.out.println(y);       
    }
    static  {

        System.out.println("In static block");
    }
    {
        System.out.println("Instance Block");
    }
    void run(){
       
        System.out.println("In Run");
    }
    static void fun(){

        System.out.println("IN Static Fun");
    }
    public static void main(String[] args) {
        MainWala obj = new MainWala();
        obj.run();
        fun();
    }
}
class Demo{

    Demo() {
        System.out.println("IN Demo Constructor");
    }

    public void finalize(){
        System.out.println("Object Deleted");
    }
}
public class Quiz_46 {
    static void Fun(int x) {

        if(x == 10){
            Demo obj = new Demo();
        }
    }
    public static void main(String[] args) throws InterruptedException{
        System.out.println("Satrt Main");
        Fun(10);
        System.gc();
        Thread.sleep(1000);
        System.out.println("End Main");

    }    
}

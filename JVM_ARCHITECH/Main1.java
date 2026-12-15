class Demo {
    int x = 10;
    static int y = 20;

    static {
        System.out.println("Inside The Static Block");
    }
    void Fun(){
        System.out.println("Non Static Method");
    }
    static void run() {
        System.out.println("In Static method");
    }
}
class DemoChild extends Demo{
    DemoChild(){
        System.out.println("In constructor DemoChild");
    }
}
public class Main1 {
    public static void main(String[] args) {
        System.out.println(Demo.y);

    }
}
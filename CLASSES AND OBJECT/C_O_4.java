class Demo {

    int x = 10;
    static int y = 20;

    static void Fun() {
        System.out.println("in fun meth");
    }
}

public class C_O_4 {
    public static void main(String[] args) {

        Demo obj = new Demo();
        System.out.println(Demo.y);
        Demo.Fun();

        System.out.println(obj.x);
    }
}

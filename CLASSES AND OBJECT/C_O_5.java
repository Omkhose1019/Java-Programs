// Accessing non-static & static directly from non static method 

public class C_O_5 {
    int  a = 10;

    static void fun() {
        System.out.println("IN fun ");
    }
    void Gun() {
        System.out.println(a);
        fun();
    }
    public static void main(String[] args) {
        C_O_5 obj = new C_O_5();
        obj.Gun();
    }
}

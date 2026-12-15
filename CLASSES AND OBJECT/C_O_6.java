public class C_O_6 {
    int  a = 10;

    static void fun() {
        System.out.println("IN fun ");
    }
    static void Gun(C_O_6 obj) {
        System.out.println(((C_O_6)obj).a);     // downcasting if prameter is Object obj
        System.out.println(obj.a);

        fun(); 
    }
    public static void main(String[] args) {
        C_O_6 obj = new C_O_6();
        obj.Gun(obj);
    }
}

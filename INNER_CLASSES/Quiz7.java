class Outer {
    int x = 10;
    void Fun() {
        System.out.println(x);
    }
}
public class Quiz7 {
    public static void main(String[] args) {
        Outer obj = new Outer() {
            int x = 20;
            void Fun() {
                System.out.println(x);      // 20
                System.out.println(super.x);// 10
            }
        };
        obj.Fun();
    }
}

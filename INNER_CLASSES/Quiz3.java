class A {
    static {
        System.out.println("In a A's Static Block ");
    }
    void methodOne() {
        class B {
            {
                System.out.println("In B's Instance Block ");
            }
            void methodTwo() {
                System.out.println("Method Two ");
            }
        }
        new B().methodTwo();
        System.out.println("Method One ");
    }
}

public class Quiz3 {
    public static void main(String[] args) {
        new A().methodOne();
    }
}

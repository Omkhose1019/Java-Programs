class A {
    void methodOne() {
        class B {
            void methodTwo() {
                System.out.println("Method Two ");
            }
        }
        new B().methodTwo();
        System.out.println("Method One ");
    }
    void methodThree() {
        methodOne();
        System.out.println("Method Three");
    }
}
public class Quiz_2 {
    public static void main(String[] args) {
        new A().methodThree();
    }
}


//    new A() :
//    This creates a new object of class A in memory.
//    But notice: we don’t store it in a reference variable like A obj = new A();.
//    It’s just an anonymous object (used only once).
//    .methodThree()
//    Immediately after creating the object, we call the method methodThree() on that object.
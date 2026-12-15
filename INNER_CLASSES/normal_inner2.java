
class Outer {
    int x = 10;

    Outer() {
        System.out.println("Outer constr");
    }

    void fun() {
        System.out.println("Outer fun");
    }

    class Inner {
        Inner() {
            System.out.println("Inner constr");
        }
        void Game() {
                System.out.println("In inner Game");
        }
    }

    void run() {
        System.out.println("Run Outer");
    }
}

public class normal_inner2 {
    public static void main(String[] args) {

        Outer obj = new Outer();
        Outer.Inner obj1 = obj.new Inner();
        System.out.println(obj.x);
        obj.fun();
        obj.run();
        obj1.Game();
    }
}

class Parent {
    int x = 10;
    void Game() {
        System.out.println("IN Game Method");
    }
}
class Child extends Parent{

    // Child Class Body
}

public class Main {

    public static void main(String[] args) {
        Child obj = new Child();
        System.out.println(obj.x);
        obj.Game();

    }
}
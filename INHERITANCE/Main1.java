class Parent {
    int x = 10;
    void Game() {
        System.out.println("IN Game-Parent Method");
    }
}
class Child extends Parent{

    int x = 20;
    void Game() {
        System.out.println("IN Game-Child Method");
    }
}

public class Main1 {

    public static void main(String[] args) {
        
        Child obj = new Child();
        System.out.println(obj.x);
        obj.Game();

        Parent obj1 = new Parent();
        System.out.println(obj1.x);
        obj1.Game();

    }
}
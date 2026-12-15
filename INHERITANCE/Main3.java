class Parent {

    Parent() {
        System.out.println("Paren-Constructor");
    }
}
class Child extends Parent {

    Child() {
        System.out.println("Child-Constructor");
    }
}
public class Main3 {
    public static void main(String[] args) {
        System.out.println("start main");
        Child obj = new Child();
        System.out.println("End main");
    }
}

//   start main
//   Paren-Constructor
//   Child-Constructor
//   End main

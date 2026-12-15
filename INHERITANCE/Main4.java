
class Parent {

    int x = 10;
    int y = 20;

    Parent() {
        System.out.println("Paren-Constructor");
    }
}
class Child extends Parent {

    int x = 30;
    int y = 40;

    Child() {
        System.out.println("Child-Constructor");
        System.out.println(super.x);
        System.out.println(super.y);
    }
}
public class Main4 {
    public static void main(String[] args) {
        System.out.println("start main");
        Child obj = new Child();
        System.out.println("End main");

        System.out.println(obj.x);
        System.out.println(obj.y);

        // if you want to acces varaibles and method of parent use super(); in child class

    }
}

class Parent {

    Parent() {
        System.out.println("Paren-Constructor");
    }
}
class Child extends Parent {

}
public class Main2 {
    public static void main(String[] args) {
        
        Child obj = new Child();

    }
}

// output : Paren-Constructor  this is because of super(); keyword

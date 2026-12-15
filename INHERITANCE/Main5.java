
class Parent {

    int x = 10;
    void Fun() {
        System.out.println("In Fun-Parent");
    }
    Parent() {
        super();        // Constructors first line must super
        super();

        // error because compiler knows to initialize parents instance variable 
        // one call is enough then why we write thi two times

        System.out.println("Paren-Constructor");
    }
}
class Child extends Parent {

    int x = 30;

    Child() {
        System.out.println("Child-Constructor");
        System.out.println(x);
        System.out.println(super.x);
        // super means Parent class name you can see in byte code 
        // in bytecode super.x is written as Parent.x  (parent class represent karto)

        // when super() it represents parent constructor
       
        System.out.println(super);
        // you can not use single super keyword like this

        System.out.println(System.identityHashCode(this));  // 112810359
        System.out.println(this);              // Child@6b95977

        // and Conversion of 6b95977 (hexa) to  -> decimal is  112810359
    }
    void Fun() {
        System.out.println("In fun-child");
        super.Fun();
    }
}
public class Main5 {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.Fun();

    }
}

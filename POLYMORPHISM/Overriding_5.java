// we cannot override private method

class Parent {
    
    private Object Fun() {
        System.out.println("Fun-Parent");
        return new Object();
    }
    Object run() {
        System.out.println("Run-Parent");
        return new Object();
    }
}
class Child extends Parent {

    String Fun() {
        System.out.println("Fun-Child");
        return "om";
    }

}
public class Overriding_5 {
    public static void main(String[] args) {
        Parent obj = new Child();
        obj.Fun();
        
        // error: Fun() has private access in Parent
        // obj.Fun();
        //    ^

    }
}

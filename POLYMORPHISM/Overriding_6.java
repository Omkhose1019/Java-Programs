// we cannot overrride final method 

class Parent {
    
    final Object Fun() {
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
public class Overriding_6 {
    public static void main(String[] args) {
        Parent obj = new Child();
        obj.Fun();
        
        //  error: Fun() in Child cannot override Fun() in Parent
        // String Fun() {
        //    ^
        // overridden method is final
    }
}


interface Parent {

}
class Child implements Parent {

}

class Demo{

    Parent game(){
        return new Child();
    }
}
public class practice {
    public static void main(String[] args) {
        
        Demo obj = new Demo();
        Child obj1 = obj.game();
    
        //  obj.game() returns type Parent (because the method’s signature says so).
        //  The compiler only sees it as a Parent object — it doesn’t know that it is actually a Child.
        //  Java does not allow implicit downcasting.
        //  To assign it to Child, you must explicitly cast:
    }
}

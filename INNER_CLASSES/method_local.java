class Outer {
    void fun() {
        System.out.println("in fun");
        
        class Inner{
            Inner(){
                System.out.println("Inner constructor");
            }
        }
        Inner obj = new Inner();
    }
}

public class method_local {
    public static void main(String[] args) {
        Outer obj = new Outer();
        obj.fun();
    
    }
}

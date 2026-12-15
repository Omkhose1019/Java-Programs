class Demo{
    void fun(){
        System.out.println("in fun Demo");
    }
}

class Outer {
    void fun(){
        System.out.println("in fun Outer");
    }
}

public class MainWala6 {
    public static void main(String[] args) {
        
        Demo obj = new Demo(){
            void fun(){
                System.out.println("in fun-MainWala6$1");
            }
        };
        obj.fun();
    }
}

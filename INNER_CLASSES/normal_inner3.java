class Outer {

    int x = 10;
    static int y = 20;
    
    void fun() {
        System.out.println("in fun outer");
    }

    static void run() {
        System.out.println("in run outer");
    }

    Outer(){
        System.out.println("outer constru");
    }

    class Inner{ 
        
        int x = 30;
        void fun() {
            System.out.println("in fun Inner");
        }
        Inner() {
            System.out.println("Inner constructor");
        }
    }
}
public class normal_inner3 {
    public static void main(String[] args) {
        
        Outer outObj = new Outer();
        Outer.Inner obj = outObj.new Inner();
        
        System.out.println(outObj.x);
        System.out.println(outObj.y);

        outObj.fun();
        outObj.run();

        System.out.println(obj.x);
        obj.fun();

    }
    
}

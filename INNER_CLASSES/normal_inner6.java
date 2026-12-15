class Outer {

    int x = 10;
    static int y = 20;

    void fun() {
        System.out.println("In fun-Outer");
    }
    static void run() {
        System.out.println("In run-Outer");
    }
    class Inner {
        public static void main(String[] args) {
                Outer obj = new Outer();
                System.out.println(Outer.y);
                System.out.println(obj.x);

               Outer.Inner obj1 = obj.new Inner();
               
        }
    }
}
public class normal_inner6 {
    
}

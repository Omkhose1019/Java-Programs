
class Outer{

    int x = 10;
    static void Fun() {
        System.out.println("IN Outer FUN ");
    }

    static class Inner{
        
        int x = 20;
        static void Fun() {
            System.out.println("IN Inner Fun ");
        }
        void Gun() {
            System.out.println(x);      // 20
            System.out.println();
            // if i have to print outer class x you must 

        }

        Inner(int x) {
            System.out.println("Inner Constructor ");
            System.out.println(x);
            System.out.println(this.x);
            
            Fun();
            Outer.Fun();
        Outer obj = new Outer();
        System.out.println(obj.x);

        }
    }
}

public class Revision4 {
    public static void main(String[] args) {
        Outer.Inner obj = new Outer.Inner(50);
        obj.Gun();

    }
}

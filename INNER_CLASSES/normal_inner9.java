class Outer {
    class Inner {
       
        final static int x = 10;
        Inner Fun() {
            System.out.println("in fun inner");
            System.out.println(this);
            return new Inner();
        }
        Inner() {
            System.out.println("inner constructor ");
        }
    }
}
public class normal_inner9 {
    public static void main(String[] args) {
        
        Outer.Inner obj = new Outer().new Inner().Fun();
        System.out.println(obj);
    }
}


// inner constructor 
// in fun inner
// Outer$Inner@6b95977
// inner constructor
// Outer$Inner@7e9e5f8a
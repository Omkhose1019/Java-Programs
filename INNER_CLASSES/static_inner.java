class Outer {
    
    int x = 10;
    static void Fun() {
        System.out.println("In fun Outer");
    }
    static class Inner {
        
        int x = 20;
        static void Fun() {
            System.out.println("In fun Inner");
        }
    }
}
public class static_inner {
    public static void main(String[] args) {
       
        Outer obj = new Outer();
        System.out.println(obj.x);
        Outer.Fun();
        
        Outer.Inner obj1 = new Outer.Inner();
        System.out.println(obj1.x);
        Outer.Inner.Fun();
      
      //  Outer.Inner obj15 = new Outer().new Inner();  we can't create object like this in static inner

        //  correct way to create object of static inner class Dont need to create object of outer class
        //  Outer.Inner obj4 =new Outer.Inner();
    }
    
}

//  we can access Method local inner class only inside that method
 
class Outer {
    
    private String Outerstr = "KHOSE";
    static int x = 10;
    
    void OuterFun() {
        System.out.println("In OuterFun");
    }
    
    void OuterMeth() {
        System.out.println("In OuterMeth");
        
        class Inner {
            void InnerMeth() {
                
                System.out.println(x);
                System.out.println(Outerstr);
                OuterFun();
            }
        }
        Inner obj1 = new Inner();
        obj1.InnerMeth();
    }
}

public class method_local2 {
    public static void main(String[] args) {
        Outer obj = new Outer();
        obj.OuterMeth();
    }
    
}

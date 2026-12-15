class Demo {
    void Gun(Float f) {
        System.out.println("IN GUN_FLOAT");
    }
}
public class C_O_17 {
    void Fun(int x) {
        System.out.println("IN FUN-int");
    }
    public static void main(String[] args) {
        
        Demo obj = new Demo();
        obj.Gun();  
      
        // required: Float
        // found:    no arguments

        C_O_17 obj1 = new C_O_17();
        obj1.Fun();
    
        //  required: int
        //  found:    no arguments

        obj.Gun(10.5f);
        obj1.Fun(29);

        // correct

    }
}

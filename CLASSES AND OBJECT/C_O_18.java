class Demo {
    void Gun(Float f) {
        System.out.println("IN GUN_FLOAT");
        System.out.println(f);
    }
}
public class C_O_18 {
    void Fun(int x) {
        System.out.println("IN FUN-int");
        System.out.println(x);
    }
    public static void main(String[] args) {
        
        Demo obj = new Demo();
        obj.Gun(34.5);
        
        // incompatible types: double cannot be converted to Float
        // obj.Gun(34.5);  
        //         ^

         obj.Gun(34.5f);

        C_O_18 obj1 = new C_O_18();
        obj1.Fun(45);

    }
}

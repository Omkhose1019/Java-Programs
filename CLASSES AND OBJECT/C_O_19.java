// no. of arguments should be ewals to the no. of arguments we are passing

class Demo {
    void Gun(Float f) {
        System.out.println("IN GUN_FLOAT");
        System.out.println(f);
    }
    void Gun(Float f,int x) {
        System.out.println("IN GUN FLOAT-INT");
    }
}
public class C_O_19 {
    void Fun(int x,float f) {
        System.out.println("IN FUN-int");
        System.out.println(x);
    }
    void Fun(float f, int x) {
        System.out.println("IN FUN FLOAT-INT");
    }
    public static void main(String[] args) {
        
        Demo obj = new Demo();     
        obj.Gun(34.5f);
        obj.Gun(34f,56);

        C_O_19 obj1 = new C_O_19();
        obj1.Fun(45,7f);
        obj1.Fun(45,5f);
        
    }
}

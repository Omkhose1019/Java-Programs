class Demo {
    Demo(Object obj) {
        System.out.println(obj);
    }
}
public class C_O_10{
    public static void main(String[] args) {
        
        Demo obj = new Demo();
        Demo obj1 = new Demo(obj);
    }
}

class Demo {
    int var = 10;
    public static void main(String[] args) {
        
        Demo obj = new Demo();
        System.out.println(++obj.var);
    }
}
public class C_O_14 {
    public static void main(String[] args) {
        System.out.println("hello world");
        Demo obj = new Demo();
        System.out.println(++obj.var);
    }
}
public class C_O_3 {
    
    Integer a = 10;
    static Integer b = 10;
    int y = 20;
    
    void Fun() {
        System.out.println("IN Fun ");
    }

    static void Gun() {
        System.out.println("In Gun");
    }

    static String str2 = "Om Khose";
    String str = "Om Khose";
    static String str1 = new String("Om Khose");

    public static void main(String[] args) {
        
        C_O_3 obj = new C_O_3();
        System.out.println(obj.a);
        System.out.println(b);
        
        System.out.println(System.identityHashCode(obj.a));
        System.out.println(System.identityHashCode(b));      

        System.out.println(obj.y);
        System.out.println(obj.str);      // static non static same for strings
        System.out.println(str1);
        obj.Fun();
        Gun();

    }
}

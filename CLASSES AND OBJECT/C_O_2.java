public class C_O_2 {
    
    int x = 10;
    int y = 20;

    void Fun(){
        static int x = 10;
        // we can not write static inside non-static 

        System.out.println("in fun");
    }

    void Gun() {
        System.out.println("in gun");
    }
    public static void main(String[] args) {
       
        static int a = 10;      
        // we can not write static inside static 

        C_O_2 obj = new C_O_2();
        System.out.println(obj.x);
        System.out.println(obj.y);
        obj.Fun();
        obj.Gun();

    }
}
class Outer{
    static {
        gun();
        System.out.println("in static block");
    }
    static class Inner{
        {
            System.out.println("in instance block");
        }
        void fun() {
            System.out.println("in fun");
            gun(); 
             // this call internally is like Outer.gun:()V
             // Outer class Initializes and static block executed first
        }
    }
    
    static void gun(){
        System.out.println("in gun");
    }
}

public class Quiz11 {
    public static void main(String[] args) {
       new Outer.Inner().fun();

    }
}

class Outer {
    
    private static class Inner {
        void Fun() {
            System.out.println("in fun");
        }
    }
    static void Gun() {
        new Inner().Fun();
        System.out.println("in gun");
    }
}
public class Quiz4 {
    public static void main(String[] args) {
        Outer.Gun();
    }
}

class Outer {
    final static class Inner {
        void Fun() {
            System.out.println("In Fun");
        }
    }
    class Inner2{
        void Gun() {
            new Inner().Fun();
            System.out.println("IN GUn ");
        }
    }
}
public class Quiz5 {
    public static void main(String[] args) {
     
        new Outer().new Inner2().Gun();
    }
}

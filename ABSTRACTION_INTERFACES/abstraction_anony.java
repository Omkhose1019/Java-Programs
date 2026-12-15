abstract class Demo {
    abstract void Gun();
}
public class abstraction_anony {
    public static void main(String[] args) {
        Demo obj = new Demo(){
            void Gun() {
                System.out.println("M4-16");
            }
        };
        obj.Gun();
    }
    
}

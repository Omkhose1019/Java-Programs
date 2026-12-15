interface Demo {
    void Fun();
    default void Gun() {
        System.out.println("Demo-Gun");
    }
}
public class interface_5 {
    public static void main(String[] args) {
        Demo obj = () -> {
            System.out.println("Fun-Lambda");
        };
        obj.Fun();
    }
}

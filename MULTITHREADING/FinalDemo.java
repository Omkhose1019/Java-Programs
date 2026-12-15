public class FinalDemo {
    FinalDemo() {
        System.out.println("Constructor");
    }
    public void finalize() {
        System.out.println("Finalize Method");
    }

    static void Gun() {
        FinalDemo obj = new FinalDemo();
    }
    public static void main(String[] args) {
        System.out.println("start Main");
        Gun();
        System.gc();
        System.out.println("End Main");
    }
}

class Demo {
    int x = 10;

    void Fun() {
        System.out.println("Demo-FUn");
    }
    void Gun() {
        System.out.println("Demo-Gun");
    }
}

public class Revision5 {

    public static void main(String[] args) {

        Demo obj = new Demo() {    
            // here name of anonymous inner class name  will be Revisioon5$1
            void Fun() {
                System.out.println("Anonymous-FUn");
            }
            void Gun() {
                System.out.println("Anonymous-Gun");
            }
        };
        obj.Fun();
        obj.Gun();
    }
}

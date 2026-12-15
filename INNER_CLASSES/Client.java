class Demo {
    void fun() {
        System.out.println("in fun");
    }
    void run(){
        System.out.println("in run Demo");
    }
}
public class Client {
    public static void main(String[] args) {

        Demo obj = new Demo() {

            void fun() {
                System.out.println("in fun Client$1");
            }
            void run(){
                System.out.println("in run Client$1");
            }

        };
        obj.fun();
        obj.run();

    }
}
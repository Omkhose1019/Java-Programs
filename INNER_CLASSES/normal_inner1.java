
class Outer {

    int x = 10;

    void fun() {
        System.out.println("in fun Outer");
    }

    class inner {

        inner(){

        }
        void run() {
            System.out.println("in run inner");

        }
    }
}

public class normal_inner1 {
    public static void main(String[] args) {
        Outer obj = new Outer();
        //obj.run();
    }

}

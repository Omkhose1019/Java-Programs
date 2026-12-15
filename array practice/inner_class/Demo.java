package inner_class;

public class Demo {
   static void fun() {
         class Inner {

            int x = 10;
            static int y = 20;

            Inner() {
                System.out.println("IN fun-INNER CONSTRUCTOR");
            }
        }
    }

    void run() {

         class Inner {
            Inner() {
                System.out.println("IN FUN CONSTRUCTOR");
            }
        }
    }

    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.run();
    }
}

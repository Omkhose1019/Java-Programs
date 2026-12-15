/*class X {
    abstract class Y{
        class Z {
            void display() {
                System.out.println("inside class z");
            }
        }
    }
    class ConcreteY extends Y{

    }
}
public class Quiz_14 {
    public static void main(String[] args) {
        
        X x = new X();
        X.Y y = x.new Y(){

        };
        X.Y.Z z = y.new Z();
        z.display();

    }
}
*/


class Parent {

    int  gun(){

        return 0;
    }
}

class Child extends Parent{

}

class Client {
    public static void main(String[] args) {
        System.out.println(gun());
    }
}
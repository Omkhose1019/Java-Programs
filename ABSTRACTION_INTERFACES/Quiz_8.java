abstract class Demo {
    abstract class Demo1{
        public class Demo2{
            public void inDemoAbs() {
                System.out.println("In Demo Abstract");
            }
        }
    }
}
public class Quiz_8 extends Demo {
    public static void main(String[] args) {
        Demo.Demo1.Demo2 obj = new Demo().new Demo1().new Demo2();
        obj.inDemoAbs();
    }
}

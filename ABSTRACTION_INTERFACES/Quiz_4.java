abstract class Demo{
    public class Demo1{
        Demo1(){
            System.out.println("Demo1 constr");
        }
    }
}
public class Quiz_4 extends Demo{
    public static void main(String[] args) {
        Demo.Demo1 obj = new Quiz_4().new Demo1();

        // Quiz_4 outer = new Quiz_4();
        // Demo.Demo1 obj1 = outer.new Demo1();
        
    }
}
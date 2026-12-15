abstract class Demo{
    public class Demo1{
        Demo1(){
            System.out.println("Demo1 constr");
        }
    }
}
public class Quiz_3 extends Demo{
    public static void main(String[] args) {
        Demo obj = new Demo(){

        };
        Demo1 obj1 = obj.new Demo1();
    }
}

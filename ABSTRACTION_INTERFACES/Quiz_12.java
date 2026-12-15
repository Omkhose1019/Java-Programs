abstract class Demo {
    class Demo1 {
        Demo1(){
            System.out.println("in abstract class");
        }
    }
}
public class Quiz_12 extends Demo{
    public static void main(String[] args) {
      Demo obj = new Quiz_12().new Demo1();
     
    }
}

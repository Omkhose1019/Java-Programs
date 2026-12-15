abstract class Demo{
    abstract class Demo1{
        public class Demo2{
            Demo2(){
                System.out.println("in Demo2");
            }
        }
    }
}
public class Quiz_1 extends Demo{
    public static void main(String[] args) {
        
        Demo obj = new Quiz_1();

        Demo obj1 = new Demo(){
                // subclassed anonymous inner class of abstract class
        };
         Demo.Demo1 obj2 = obj1.new Demo1(){

        };
        Demo.Demo1.Demo2 obj3 = obj2.new Demo2();

    }
} 


// output : in Demo2
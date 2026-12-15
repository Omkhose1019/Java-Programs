/*abstract class grandparent{
    abstract void m1();
    abstract void m2();
}
abstract class parents extends grandparent{
    abstract void m3();
    abstract void m4();

}
public class Quiz_2 extends parents {
    public  void m4(){};
    public  void m3(){};
    public  void m2(){};
    public  void m1(){};
    public static void main(String[] args) {
        System.out.println("HEllo");
    }
}*/


abstract public class Quiz_2 {

    private abstract void method1();

    // error: illegal combination of modifiers: abstract and private
    // private abstract void method1();
    //                      ^
    
}
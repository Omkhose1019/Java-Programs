import java.io.IOException;
class Parent {
    void m1() throws Exception {
        System.out.println("Inside m1-parent");
    }
}
public class Quiz_12 extends Parent{
    void m1() throws IOException {
        System.out.println("Inside m1-child");
    }
    public static void main(String[] args) {
        Quiz_12 obj = new Quiz_12();
        obj.m1();
    }
}


// main method should also throw IOException

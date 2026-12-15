import java.io.IOException;

class Parent{
    void Fun() throws RuntimeException{
        System.out.println("inside the parent fun method ");
    }
}
class Quiz_8 extends Parent {
    void Fun() throws IOException{
        System.out.println("inside child fun");
    }
    public static void main(String[] args) {
        // Quiz_8 obj = new Quiz_8();
        // obj.Fun();
        
        //1. if parent's method Does not throws any exception,
        //   then child's method should not throws any exception

       // 2.  if parent's method throws any exception child method should throws same exception

        // 3. If the parent class method throws an exception, 
        //    then the child class does not need to throw the exception.
}
}

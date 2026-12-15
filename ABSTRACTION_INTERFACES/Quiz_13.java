abstract class Demo {
    abstract int var1;
    abstract float var2;
    abstract void sqr();
    
    //Abstract means "incomplete, must be implemented by subclass."
    //Methods can be abstract, because a subclass can override them and provide implementation.
    //But variables cannot be abstract, because a variable is just a piece of memory to hold data. 
    //There’s nothing to "implement" in a subclass.
}
public class Quiz_13 extends Demo{
    public static void main(String[] args) {
        
        Demo obj = new Quiz_13();

        public int var1 = 100;
        float var2 = 200;

        public void sqr() {
            System.out.println("sqr = num*num");
        }
    }

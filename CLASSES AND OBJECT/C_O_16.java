class Demo{
    void Fun() {
        System.out.println("IN FUN");
    }
}
public class C_O_16 {
    void Run() {
        System.out.println("IN RUn");
    }
    public static void main(String[] args) {
        Run();
        Demo.Fun();       
        // Fun() : error non-static method Fun() cannot be referenced from a static context
        // not cant find symbol Because of Classname
    }
}

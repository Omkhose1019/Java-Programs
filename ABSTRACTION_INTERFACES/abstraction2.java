abstract class Parent{
   
    int x =10;                  //   we can write variables inside abstract class
    static int y = 20;
   
    void fun() {
        System.out.println("in fun parent");
    }
    abstract void run();
}
class Child extends Parent{
    void run(){

    }
}

public class abstraction2 {
    public static void main(String[] args) {
        Parent obj = new Child();
    }
    
}

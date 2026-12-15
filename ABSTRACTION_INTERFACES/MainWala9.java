interface A {
    void show();
    default void display(){
        System.out.println("90 hz display");
    }
    static void Game(){
        System.out.println("PUBG-MOBO");
    }
}

interface B {
    
    int x= 10;
    static int y = 20;      // we can write variables inside interface
    
    void display();
    void show();
}

class C implements A, B {
    public void show() {
        System.out.println("show from A");
    }

    public void display() {
        System.out.println("display from B");
    }
}

public class MainWala9 {
    public static void main(String[] args){
        
        B obj = new C();
        obj.display();
    }
    
}

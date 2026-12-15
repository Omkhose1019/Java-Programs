class Demo {
    static void game() {
        System.out.println("temple run");
    }
}

class DemoChild extends Demo {
    static void game() {
        System.out.println("pubg");
    }
    void gun(){
    game();             // pubg
    super.game();       // temple run
}
}

public class abstraction1 {
    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.game();

        DemoChild obj1 = new DemoChild();
        obj1.game();
        obj1.gun();
        
        Demo obj2 = new DemoChild();
        obj2.game();
 
    }

}

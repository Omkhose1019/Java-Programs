// inside interface all abstract methods are by default public abstract 

interface Demo {
    
    void Game();    // internally -> public abstract  void Game();
    void Sport();   // internally -> public abstract  void Game();

}
class DemoChild implements Demo {
    public void Game() {
        System.out.println("PUBG MOBILE");
    }
    public void Sport() {
        System.out.println("Futbol");
    }
}

public class interface_1 {
    public static void main(String[] args) {
        
    }
}

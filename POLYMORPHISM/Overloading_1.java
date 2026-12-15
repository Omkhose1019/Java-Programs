// Overlaoding similar words
// early binding == static binding == compile-time polymorphism

class KHOSE {
    void Game(int x ) {
        System.out.println(" 1-para int ");
    }
    void Game(int x , int y) {
        System.out.println(" 1 para int-int ");
    }
    void Game() {
        System.out.println(" no para ");
    }
}

public class Overloading_1 {
    public static void main(String[] args) {
        KHOSE obj = new KHOSE();

        // jith no. of ardument == parameter tya game la call
       
        obj.Game();
        obj.Game(10);
        obj.Game(50, 70);

    }
}
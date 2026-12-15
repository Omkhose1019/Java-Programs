class Outer {
    
    Outer() {
        System.out.println("IN Outer Constructor ");
    }
    static int x = 10;
    void Game() {
        System.out.println("In Game Outer ");
    }
    class Inner {
        Inner() {
            System.out.println("IN INner Constructor ");
        }
        static int x = 20;
        void Game() {
            System.out.println("IN Game Inner");
        }
    }
}

public class Revision {
    public static void main(String[] args) {
        
        // Outer.Inner obj = new Outer.Inner();
        // an enclosing instance that contains Outer.Inner is required
        // Outer.Inner obj = new Outer.Inner();
        //                   ^

        // Outer Outobj = new Outer();
        // Outer.Inner Innobj = Outobj.new Inner();        // correct way
        
        Outer.Inner Innobj1 = new Outer().new Inner();  // another way 
        // when you have to access only inner class use this
        // call to the outer constructor and Inner constructor both

        System.out.println(Outer.Inner.x);
        Innobj1.Game();
        
    }
}

// we can access static and non static directly from inner class 

class Outer {
    
    Outer() {
        System.out.println("IN Outer Constructor ");
    }

    int y = 50;
    static int x = 10;
    void Game() {
        System.out.println("In Game Outer ");
    }

    class Inner {
       int  y = 100;
        Inner(int y ) {
            System.out.println("IN INner Constructor ");
            System.out.println(x);

            System.out.println(this.y);         //   70
            System.out.println(Outer.this.y);   //   50  
            // this is used to access global variables 
            // and Outer.this.y this line means Outer cha global variable access kar
            // and outer chya fkt global variable ani methods access karu shakato 
            // karan local can not acccessable outside scope 
            Game();

        }
    }
}

public class Revision1 {
    public static void main(String[] args) {
        
        Outer.Inner obj = new Outer().new Inner(70);
    }
}

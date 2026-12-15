class Outer{
    
    int x = 10;
    static void Game() {
        System.out.println("Outer-Game");
    }
    static class Inner{
        int x = 20;
         void game() {
            System.out.println("inner-game");
            System.out.println(x);
            Outer.Game();
            Outer obj = new Outer();
            System.out.println(obj.x);
        }
    }
}
public class static_inner2 {
    public static void main(String[] args) {
        Outer.Inner obj = new Outer.Inner();
        obj.game();
    }
}

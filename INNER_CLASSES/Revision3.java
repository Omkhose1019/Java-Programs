class Outer {
   
    int x = 10;
    static void Game() {
        System.out.println("PUBG MOBILE ");
    }

    static class Inner{
        Inner() {
            System.out.println("Static Inner-Constructor ");
            System.out.println(x);
            Game();
        }
    }
}
public class Revision3 {
    public static void main(String[] args) {
       Outer.Inner obj = new Outer.Inner();
     
      // Outer.Inner obj1 = new Outer.Inner(obj1);
      // 1.You can’t pass obj1 before it exists
      // On the right-hand side, you are trying to create a new object using obj1.
      // But on the left-hand side, obj1 itself is being declared for the first time.
      // At that point, obj1 doesn’t exist yet → it’s undefined, so you can’t pass it.
    
    }
}

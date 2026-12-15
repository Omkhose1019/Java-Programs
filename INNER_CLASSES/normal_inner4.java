class Outer {
    
    Outer(){

        Inner obj1 = new Inner();
        System.out.println(obj1.x);
        obj1.fun(500);
    }
    void Game() {
        
        Inner obj1 = new Inner();
        System.out.println(obj1.x);
        obj1.fun(600);
    }

    class Inner {
        
        int x = 10;
        void fun(int x) {
            System.out.println("in fun inner");
            System.out.println(x);
            System.out.println(this.x);
        }
    }
}
public class normal_inner4 {
    public static void main(String[] args){
        Outer obj = new Outer();
        obj.Game();
    }
    
}

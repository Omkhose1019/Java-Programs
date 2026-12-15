class Outer{
    int x = 10;
    static int y = 20;

    Outer(){
        System.out.println("Outer constr");
    }
    class Inner{
        
        int x = 30;
            Inner(int x) {
                System.out.println("Inner constr");
                System.out.println(x);
                System.out.println(this.x);
                System.out.println(Outer.this.x);
            }
    }
}
public class normal_inner8 {
    public static void main(String[] args) {
         Outer.Inner obj = new Outer().new Inner(50);
    }
    
}

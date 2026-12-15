class Outer {
    
    int x = 10;
    static int y = 20;

    void Pubg(){
        System.out.println("VICTOR");
    }
    static void FreeFire(){
        System.out.println("GoGo-GoGo");
    }
    class Inner{
        Inner(){
            System.out.println(x);
            System.out.println(y);
            Pubg();
            FreeFire();
        }
    }
}
public class normal_inner7 {
    public static void main(String[] args) {
        
    Outer.Inner obj = new Outer().new Inner();
    }
}


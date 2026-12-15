// Real-Time Example Of Interface

interface Mother {               
   
    int x = 10;
    void Health();
    void GoodFelloShip();

}

class Son implements Mother {

    public void Health(){
        System.out.println("Healthy-Diet");
    }

    public void GoodFelloShip(){
        System.out.println("Make Good Friends");
    }
}
public class MainWala2 {
    public static void main(String[] args) {
        
        Mother Obj = new Son();
        Obj.GoodFelloShip();
        Obj.Health();
    }
}

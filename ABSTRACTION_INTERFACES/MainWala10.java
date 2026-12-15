// while usung lambda function there should be only one abstract method oherwise error

interface Doller {
    
    void FlipFop();
    default void SunSet() {
        System.out.println("Doller-SunSet");
    }
}
class DollerChild implements Doller{
    
    public void FlipFop(){
        System.out.println("DollerChild-FlipFop");
    }
    public void SunSet(){
        System.out.println("DOllerChild-SunSet");
    }
}
public class MainWala10 {
    public static void main(String[] args) {
        Doller obj = ()-> {
            System.out.println("Lambda-FlipFop");
        
            /*void SunSet() {
                System.out.println("Not GooD");     // we cant override another method while using lambda func
            }*/
         };        
        obj.FlipFop();
        
        Doller obj1 = new DollerChild();
        obj1.SunSet();
        obj1.FlipFop();

    }
    
}

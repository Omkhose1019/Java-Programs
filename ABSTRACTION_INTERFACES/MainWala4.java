// we can not override methods in case of static keyword

interface MacD{

    static public void Burger() {                  // static keyword 
      System.out.println("Making-Burgers");
   }
    static public void Fries(){                    // static keyword
      System.out.println("Making-Fries");
   }
   void Revenue();
}

class SinhgadMacD implements MacD{
    public void Burger(){                           // can not override this method
        System.out.println("Making-Burgers");
    }
   public void Revenue() {
      System.out.println("1cr");
   }
}
class DhayariMacD implements MacD{

   public void Revenue() {
      System.out.println("1.5cr");
   }
}
class PetrolMacD implements MacD{

   public void Revenue() {
      System.out.println("2cr");
   }
}
public class MainWala4 {
    public static void main(String[] args){

        MacD obj = new SinhgadMacD();
      //  obj.Burger();                                   // error
    }
}

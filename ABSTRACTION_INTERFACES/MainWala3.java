// Code Redandancy , in this we write a same code in different classes

/*interface MacD{

   void Burger();
   void Fries();
   void Revenue();

}
class SinhgadMacD implements MacD{

   public void Burger(){
      System.out.println("Making-Burger");
   }
   public void Fries() {
      System.out.println("Making-Fries");
   }
   public void Revenue(){
      System.out.println("1cr");
   }
}
class DhayariMacD implements MacD{

   public void Burger(){
      System.out.println("Making-Burger");
   }
   public void Fries() {
      System.out.println("Making-Fries");
   }
   public void Revenue(){
      System.out.println("1.5cr");
   }
}
class PetrolMacD implements MacD{

   public void Burger(){
      System.out.println("Making-Burger");
   }
   public void Fries() {
      System.out.println("Making-Fries");
   }
   public void Revenue(){
      System.out.println("2cr");
   }
}
public interface MainWala3 {
    public static void main(String[] args) {
      
    }
}
*/


// to solve this problem (same code writing multiple times ) java Introduced keyword  'default' 
// we can give body to the methods using default keyword overrinding can be done in case of default keyword
// Now above code will be....


interface MacD{

   default public void Burger() {                  //  default keyword
      System.out.println("Making-Burgers");
   }
   default public void Fries(){                    // default keyword
      System.out.println("Making-Fries");
   }
   void Revenue();
}
class SinhgadMacD implements MacD{

   public void Burger() {                          // Can be override this method
      System.out.println("Making-Burgers-SinhgadMacD");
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
class MainWala3{
   public static void main(String[] args){

      SinhgadMacD obj1 = new SinhgadMacD();
      DhayariMacD obj2 = new DhayariMacD();
      PetrolMacD obj3 = new PetrolMacD();

      obj1.Revenue();
      obj2.Revenue();
      obj3.Revenue();

      obj1.Burger();
      obj1.Fries();

      obj2.Burger();
      obj2.Fries();

      obj3.Burger();
      obj3.Fries();
   }
}
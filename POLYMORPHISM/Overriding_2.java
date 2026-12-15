// fkt return type same nasel tar error 
// return type ani parameters same nasel tr acted as different methods in parent and child

class Parent {

    int  Marry() {
        System.out.println("Disha ");
        return 0;
    }
}
class Child extends Parent{
      void Marry() {
        System.out.println(" Geeta ");

    // error: Marry() in Child cannot override Marry() in Parent
    // void Marry() {
    //       ^

    }
}
public class Overriding_2 {
    public static void main(String[] args) {
        
        Parent obj = new Child();
        obj.Marry();
    }
}


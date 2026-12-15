// method signature ch same nasel tr no error

class Parent {

    int Marry(String str) {
        System.out.println("Disha ");
        return 0;
    }
}
class Child extends Parent{
      void Marry() {
        System.out.println(" Geeta ");
    }
}
public class Overriding_3 {
    public static void main(String[] args) {
        
        Parent obj = new Child();
        obj.Marry();
        // error due to without parameter Marry() method parent class madhe nahi

        Child obj2 = new Child();
        obj2.Marry();       // calls method inside Child class

    }
}



// compiler pahil method signature check karato nantar return value 
// jar same asel tr overriding otherwise error

class Parent {

    int Marry(String str) {
        System.out.println("Disha ");
        return 0;
    }
}
class Child extends Parent{
      void Marry(String str) {
        System.out.println(" Geeta ");
    }
}
public class Overriding_4 {
    public static void main(String[] args) {
        
        Parent obj = new Child();

    }
}

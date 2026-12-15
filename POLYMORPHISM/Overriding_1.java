// in overriding method signature as well as return type should be same 
// parent-child relation should be there


class Parent {

    void Marry() {
        System.out.println("Disha ");
    }
}
class Child extends Parent{
      void Marry() {
        System.out.println(" Geeta ");
    }
}
public class Overriding_1 {
    public static void main(String[] args) {
        
        Parent obj = new Child();
        obj.Marry();
    }
}

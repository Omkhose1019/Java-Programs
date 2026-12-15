abstract class Parent {
    Parent(){
        System.out.println("Parent constr");
    }
    void Career() {
        System.out.println("Software Engineer");    
    }

     abstract void flat();

    public abstract void Marry();      // 66 % abstraction
}

class Child extends Parent {
    void flat() {
        System.out.println("Flat");
    }

    public void Marry() {
        System.out.println(" xyz ");
    }
}

public class MainWala1 {
    public static void main(String[] args) {

        // Parent obj = new Parent(); we can not create object of abstract class but
        // (class have Constructor)

        Parent obj  = new Child();
        // we can give reference of abstract class

        obj.Career();
        obj.Marry();
    
    }
}

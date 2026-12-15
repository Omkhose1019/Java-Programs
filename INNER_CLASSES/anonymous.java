
class Parent {
    void Marry() {
        System.out.println("sara-sara");
    }
}
class Child extends Parent{
    void Marry() {
        System.out.println("Lara-Lara");
    }
}
public class anonymous {
    public static void main(String[] args) {
        
        Parent obj = new Parent();      // Marry should be present in Parent class (reaference)
        obj.Marry();                    // Sara-sara

        Child obj1 = new Child();
        obj1.Marry();                   // Lara-Lara

        Parent obj2 = new Child();      // Marry should be present in Parent class (reaference)
        obj2.Marry();                   // Lara-Lara
    }
    
}

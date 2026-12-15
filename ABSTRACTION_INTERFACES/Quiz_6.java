abstract class One{
    public One() {
        System.out.println("One");
    }
    abstract void abstractmethod();
}
class Two extends One {
    
    public Two() {
        System.out.println("Two");
    }
    void abstractmethod(){
        System.out.println("Three ");
    }
}
public class Quiz_6 {
    public static void main(String[] args) {
        One one = new Two();
        one.abstractmethod();
    }
}

// One 
// Two
// Three 
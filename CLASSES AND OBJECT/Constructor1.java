
class Pedri {

    Pedri(Float f) {
        System.out.println("IN PEDRI CONSTR ");
        return ;        // we can write explicitly 

    }
}

public class Constructor1 {
    public static void main(String[] args) {
       
        System.out.println("Start code ");
        Pedri obj = new Pedri(23.4f);       // implicit call to the constructor
        System.out.println("End code");

    }
}

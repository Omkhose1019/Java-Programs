class Client {
    Client() {
        //this(10);
        
        // when we write this() super() is not the first line here 
        // super() & this() can never be togethet

        System.out.println("no arg constr");
    }
    Client(int x) {
        
        // here will be the super() line 
        // and call to the parent constructor happens from here
        
        System.out.println("int arg-constru");
    }
}

public class this_Ref8 {
    public static void main(String[] args) {
        
    }
}

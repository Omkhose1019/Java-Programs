

class Client {
    Client() {
        this(10);               

        // this is called constructor chainning using this keyword
        // here recurssive call is not valid like we cannot write this() in this keyword

        // if you see in bytecode of Client class you will see 

        // invokespecial #1                  // Method "<init>":(I)V
        // "<init>":(I)V means:  (Mazya class chya constr la call kar jyacha parameter ek int ahe)
        // 👉 “Call the constructor that takes one int parameter and returns nothing.”
    
        System.out.println("no arg-arguments");
    }
    Client(int x) {
        this(10,20);
        
        // invokespecial #21                 // Method "<init>":(II)V
        // this means call the constructor that takes int int parameter and return nothing

        System.out.println("int para-constr");
    }
    Client(int x,int y) {
        System.out.println("int-int para-constru");
    }
}

public class this_Ref7 {
    public static void main(String[] args) {
        
        Client obj1 = new Client();
        Client obj2 = new Client(10);
        Client obj3 = new Client(10,20);

    }
}

// output : 
// int-int para-constru
// int para-constr
// no arg-arguments
// int-int para-constru
// int para-constr
// int-int para-constru
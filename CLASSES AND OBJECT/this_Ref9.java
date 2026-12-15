// we can not give recurssive calls like this because we should visit the parent constru
// to initialize instances and due to recursion this is not posible 

class Client {
    Client(){
        this(10);

    }
    Client(int x) {
        this(10,20);

    }
    Client(int x, int y) {
        this();

    }

    //  error: recursive constructor invocation
    //     this();
    //     ^

}
public class this_Ref9 {
    public static void main(String[] args) {
        
    }
}

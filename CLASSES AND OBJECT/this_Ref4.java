
// We can multipple constructor with different parameters 
class Client{
    Client() {
        System.out.println("no arg-arguments");
    }
    Client(int x) {
        System.out.println("int para-constr");
    }
}
public class this_Ref4 {
    public static void main(String[] args) {
        
        Client obj = new Client();
        Client obj1 = new Client(10);
        
    }
}

class Client{
    
    Client(Client this) {
        System.out.println("no arg-arguments");
    }
    Client(Client this,int x) {
        System.out.println("int para-constr");
    }

    // error: receiver parameter not applicable for constructor of top-level class
    // Client(Client this,int x) {
    //               ^

    Client(int x) {

    }
    Client(int y) {

    }
    
    // error: constructor Client(int) is already defined in class Client
    // Client(int y) {
    // ^

}
public class this_Ref5 {
    public static void main(String[] args) {
        
        Client obj = new Client();
        Client obj1 = new Client(10);
        
    }
}

class Object{
    Object(){
        System.out.println("Object constructor");
    }
}
class Client {
    Client() {
        System.out.println("no arg-arguments");
    }
    Client(int x) {
        System.out.println("int para-constr");
    }
    Client(int x,int y) {
        System.out.println("int-int para-constru");
    }
}
public class this_Ref6 {
    public static void main(String[] args) {
        
        Client obj1 = new Client();
        Client obj2 = new Client(10);
        Client obj3 = new Client(10,20);

    }
}


// no arg-arguments
// int para-constr
// int-int para-constru


// But this is just another class named Object in your package.
// The Client class is not extending your Object. It’s extending java.lang.Object (the default).
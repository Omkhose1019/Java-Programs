class Client {
    void Fun(int x, float y) {
        System.out.println("int-float");
    }
    void Fun(float x, int y) {
        System.out.println("float-int ");
    }
}
public class Overloadin_4 {
    public static void main(String[] args) {
       
        Client obj = new Client();
        obj.Fun(10,20 );
        obj.Fun(10.5f,20.5f);
        // first it checks for exact match if not matched promotion of arguments 

        // error: reference to Fun is ambiguous
        // obj.Fun(10,20);
        //    ^
    }
}


// double
// float
// long
// int
// char
// short
// byte

// in above list from top to bottom demotion happening 
// when there is demotion  :   error
// when there is promotion :   no error

class Client{
    void Fun(char x,char y) {
        System.out.println("IN FUN");
        System.out.println(x);
        System.out.println(y);
    }
    void Run(double a,float b) {
        System.out.println("IN RUN");
        System.out.println(a);
        System.out.println(b);
    }
}
public class C_O_20 {
    public static void main(String[] args) {
        
        Client obj = new Client();

        obj.Fun('A', 'B');
        obj.Fun(65, 66);
        obj.Run(065, 066);        
        obj.Run('R', 'S');
        obj.Run(10, 20);
        obj.Run(10.5, 20.5);
        obj.Run(10.5f, 20.5f);
        obj.Run(10.5f, 20);
        obj.Run(10.5, 20.5f);

        // Remember above list OF datatypes never this kind of error happens

    }
}

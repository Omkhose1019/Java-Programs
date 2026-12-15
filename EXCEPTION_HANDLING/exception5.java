import java.io.*;

public class exception5 {

    void fun() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter Integer Value : x ");
        int x = Integer.parseInt(br.readLine());

        System.out.println("Enter Integer Value : y ");
        int y = Integer.parseInt(br.readLine());

        System.out.println(x / y);
    }

    public static void main(String[] args) throws IOException {

        // throws IOException how it helps :
        // We are saying: "I’m not handling it, the caller of this method must handle
        // it"
        // You do not handle it inside the method, but you declare that,
        // this method can throw the exception.

        exception5 obj = new exception5();
        obj.fun();

    }

}
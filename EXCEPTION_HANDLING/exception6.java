import java.io.*;

public class exception6 {
    void fun() throws IOException {
        System.out.println("IN FUN ");
    }

    public static void main(String[] args) throws IOException {
        exception6 obj = new exception6();
        obj.fun();

        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);

        String str = br.readLine();
        System.out.println(str);

    }
}

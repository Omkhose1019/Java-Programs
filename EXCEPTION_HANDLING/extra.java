import java.io.*;
import java.util.*;
public class extra {

    public static void main(String[] args)throws IOException {
        Scanner sc = new Scanner(System.in);
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        br.close();

        System.out.println("ENTER VALUE :");
        int x = sc.nextInt();

        System.out.println("user's value is :"+x);
    }
}

//   When you call br.close():
//   It tells the InputStreamReader to close.
//   The InputStreamReader then closes System.in.
//   Once System.in is closed, any object using it (including your Scanner sc) can no longer read from it.
//   So when sc.nextInt() tries to read, it finds the input stream already closed and throws an error.
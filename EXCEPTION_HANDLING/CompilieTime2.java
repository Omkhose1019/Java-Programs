import java.io.*;

public class CompilieTime2 {
    public static void main(String[] args)throws IOException {  
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter First String :");
        String str = br.readLine();
        System.out.println(str);

        br.close();

        System.out.println("Enter Second String :");
        String str1 = br.readLine();
        System.out.println(str1);

    }
}


//  Enter First String :
//  ok
//  ok
//  Enter Second String :
//  Exception in thread "main" java.io.IOException: Stream closed
//          at java.base/java.io.BufferedReader.ensureOpen(BufferedReader.java:127)
//          at java.base/java.io.BufferedReader.readLine(BufferedReader.java:325)
//          at java.base/java.io.BufferedReader.readLine(BufferedReader.java:400)
//          at CompilieTime2.main(CompilieTime2.java:14)
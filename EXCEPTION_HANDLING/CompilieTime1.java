import java.io.*;

public class CompilieTime1 {
    public static void main(String[] args) throws Exception{  
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter First String :");
        // br.close();
        String str = br.readLine();

        // unreported exception IOException; must be caught or declared to be thrown
        // String str = br.readLine();
        //                       ^

    }
}

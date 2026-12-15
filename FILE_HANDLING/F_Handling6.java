// reading data from from existing file 
import java.io.FileReader;
import java.io.IOException;
import java.io.FileNotFoundException;

public class F_Handling6 {
    public static void main(String[] args) throws FileNotFoundException , IOException {
        // better to throws IOException only beacause read() method throws IOException 
        // and we can throws IOException only because it is parent 
        
        FileReader fr = new FileReader("Incubators.txt");

        // FileReader fr = new FileReader("Biencaps.txt");
        // Exception in thread "main" java.io.FileNotFoundException: Biencaps.txt (The system cannot find the file specified)

        int ch = 0;
        while((ch = fr.read())!= -1){
            System.out.print((char)ch);
        }
        //fr.close();
    }
}

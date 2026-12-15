// FileNotFoundException

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class CompilieTime4 {
    public static void main(String[] args)throws IOException {
       
        File fobj = new File("abc.txt");
        FileReader fr = new FileReader(fobj);

        System.out.println(fr.read());
    }
}

 // unreported exception FileNotFoundException; must be caught or declared to be thrown
 //        FileReader fr = new FileReader(fobj);
 //                        ^


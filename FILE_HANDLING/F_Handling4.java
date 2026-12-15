// Write to file using FileWirter
// Write -> (class) its Parent class is Writer (Writer)

import java.io.FileWriter;
import java.io.IOException;

public class F_Handling4 {
    public static void main(String[] args) throws IOException {

        FileWriter obj = new FileWriter("Incubators.txt",true);
        // ha append cha call ahe if true -> add words after 2nd time run
        // if false -> previous file la replace karto   imp
        // by default second parameter is false

        // ha class File asel tar tya madhe data lihato nasel tr naveen file create karun tyat lihato 
        // The constructor itself throws IOException if the file cannot be created or opened 
        // (e.g., no write permission, invalid path, disk error)

        obj.write("React_js\n");
        obj.write("Flutter\n");
        obj.write("Spring_Boot\n");

        obj.close();

    }
}

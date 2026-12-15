import java.io.*;
public class F_Handling1 {
    public static void main(String[] args)throws IOException{
        
        File obj = new File("Incubator.txt");
        // File and its related classes are in the io package
        // a.out is a executable file
        
        Boolean what =  obj.createNewFile();
        System.out.println(what);
        
        // public boolean createNewFile() throws java.io.IOException;  internally this method Throws IOException
        // true → A new, empty file was successfully created.
        // (Means the file did not exist before, and now it exists.)
        // false → The file already exists, so no new file was created.

        File DirObj =new File("Java2024");
        DirObj.mkdir();     // Return value Boolean
        // java Unix chi file syatem follow kart karn mkdir hi uix chi command ahe

        // and If i want to create file inside Java2024 folder ->

        File obj2 = new File(DirObj,"Core@web");
        // 1st parameter jya folder madhe ani 2nd parameter name of file
        obj2.createNewFile();
        
    }
}
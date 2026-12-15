// how many files inside the particuler folder 

import java.io.*;
public class F_Handling2 {
    public static void main(String[] args) {
        
//      File fobj = new File("C:\\Users\\om arvind khose\\OneDrive\\Desktop\\JAVA\\INHERITANCE");
        //File fobj1 = new File("FILE_HANDLING");
        
        // Exception in thread "main" java.lang.NullPointerException: Cannot read the array length because "<local2>" is null
        // at F_Handling2.main(F_Handling2.java:14)
        
        // File fobj2 = new File("../INHERITANCE");
        File file = new File("C:\\Users\\om arvind khose\\OneDrive\\Desktop\\JAVA");
        // File fobj2 = new File("./../INHERITANCE");     no error correct 

        // File fobj2 = new File("/../INHERITANCE");  same exception


        // we have given absolute path using pwd command
        // String[] names = fobj2.list();   // public java.lang.String[] list();
        String[] names = file.list();   // public java.lang.String[] list();

        System.out.println(names.length);
        // output is 14 and you will see in you Folder name INHERITANCE total file are 14 
        for(int i = 0;i<names.length;i++) {
            //System.out.println(names[i]);

        }
    }
}

        // Case A: ../
        // Means:
        // "From my current directory, go up one level to the parent."


        // Case B: ./../
        // Means:
        // "Start at current directory (./), then go up one (../)."
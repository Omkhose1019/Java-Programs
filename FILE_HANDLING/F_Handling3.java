import java.io.*;

public class F_Handling3 {
    public static void main(String[] args) {

        File obj = new File("C:\\Users\\om arvind khose\\OneDrive\\Desktop\\JAVA\\MULTITHREADING");
        System.out.println(obj.isDirectory());
        System.out.println(obj.isFile());

        File[] names = obj.listFiles();
        
        // It then creates a new File object for each entry (file or subdirectory) found inside.
        // These File objects are returned in an array (File[]).

        // String []nm = obj.list();
        /*for (int i = 0; i < names.length; i++) {
            System.out.println(names[i]);

        }*/


        int DirCount = 0;
        int FileCount = 0;

        for(int i = 0;i<names.length;i++) {
        if(names[i].isDirectory()){
         DirCount++;
         }else if (names[i].isFile()) {
         FileCount++;
         }
         }
         System.out.println(DirCount);
         System.out.println(FileCount);
    }
}

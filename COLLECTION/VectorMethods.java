// vector and ArrayList are same but only difference is vector is synchronized (Thread Safe)

import java.util.*;

public class VectorMethods {
    public static void main(String[] args) {
        
        Vector vt = new Vector();

        vt.addElement(10);
        vt.addElement(20);
        vt.addElement(30);
        vt.addElement(40);
        vt.addElement(50);
        vt.addElement(50);
        vt.addElement(50);
        vt.addElement(50);
        vt.addElement(50);
        vt.addElement(50);
        vt.addElement(50);

        System.out.println(vt);
        System.out.println(vt.capacity());
    }
}

import java.util.*;
public class ForEach1 {
    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
    
        System.out.println(al);

       // for( Integer x : al){
       //     System.out.println(x);
       // }
       // incompatible types: Object cannot be converted to Integer
       // for( Integer x : al){
       //                  ^

        // for( Integer x : (Integer) al ){        // data type is needed
        //     System.out.println(x);
        // }        al ha ArrayList cha object ahe and (Integer) al it says to convert all Arraylist 
        //          to Integer which is wrong
        //  incompatible types: ArrayList cannot be converted to Integer
        // for( Integer x : (Integer) al ){        // data type is needed
        //                            ^

        for( Object x : al){
            System.out.println(x);
        }

    }
}

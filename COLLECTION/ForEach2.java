import java.util.*;
public class ForEach2 {
    public static void main(String[] args) {
        
        ArrayList<Integer> al = new ArrayList<Integer>();

        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);

        System.out.println(al);

        for (Integer integer : al) {
            System.out.println(integer);        // Fine because we have specified <Integer> above
        }
        
    }
}

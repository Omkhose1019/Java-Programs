import java.util.ArrayList;

public class Quiz_9 {
    public static void main(String[] args) {
        
        ArrayList a = new ArrayList<>(5);

        a.add(4*1);
        a.add(4*2);
        a.add(4*3);

        System.out.println(a);
         System.out.println(a.size());
         a.trimToSize();
         System.out.println(a.size());

    }
}

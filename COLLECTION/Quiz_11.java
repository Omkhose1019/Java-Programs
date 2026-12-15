import java.util.ArrayList;

public class Quiz_11 {
    public static void main(String[] args) {
        
        ArrayList<Integer> a = new ArrayList<Integer>(5);   // here list returns Integer type of object
        // ArrayList a = new ArrayList(5);       for this error here list returns Object type

         for(int i = 0 ; i < 5 ; i++){
            a.add(i);
         }

         for(Integer course : a){
            System.out.println(course);
         }

    }
}

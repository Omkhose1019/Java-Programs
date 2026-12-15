import java.util.*;

public class Quiz_15 {
    public static void main(String[] args) {
        
        ArrayList<Integer> arr = new ArrayList<Integer>(5);
        arr.add(10);
        arr.add(11);
        arr.add(12);
        arr.add(15);
        arr.add(18);

        ListIterator<Integer> itr = arr.listIterator(3);
        // parameter 3 means listiterator starting from index 3
        /*while (itr.hasNext()) {
            System.out.println(itr.next());
        }*/

        // while(itr.hasPrevious()){
        //     System.out.println(itr.previous());
        // }
        // after coommenting above while loop now cursor is at the begining hence while 
        // checking condition hasPrevious it returns false hence no output

        while(itr.hasNext()){
            System.out.print("\t"+itr.next()); // \t means Horizontal tab
        }
        System.out.println();
    }
}

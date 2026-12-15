import java.util.LinkedHashSet;

public class Quiz_36 {
    public static void main(String[] args) {
        
        LinkedHashSet hs = new LinkedHashSet<>();

        hs.add(2021);
        hs.add(2022);

        LinkedHashSet hs2 = new LinkedHashSet<>();

        hs2.add(2021);
        hs2.add(2022);

        if(hs.hashCode() == hs2.hashCode())
            System.out.println("#equal");        

            // concept
            // The hash code of a set is defined to 
            // be the sum of the hash codes of the elements in the set.”
    }
}

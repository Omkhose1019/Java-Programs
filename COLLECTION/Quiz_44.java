import java.util.*;
public class Quiz_44 {
    public static void main(String[] args) {
        
        NavigableSet<String> str = new TreeSet<>();

        str.add("C");
        str.add("CPP");
        str.add("Java");
        str.add("DSA");

        try{

            str.removeAll(str);
            str.add(null);
            System.out.println(str);
        }catch(NullPointerException nn){
            System.out.println("Caught Nullpointer :"+ nn.getMessage());
        }
    }
}

import java.util.HashSet;

public class Quiz_29 {
    public static void main(String[] args) {
        
        HashSet h = new HashSet<>();

        h.add("null");
        h.add("Google");
        h.add("null");
        h.add("Microsoft");
        h.add("Adobe");

        for( Object names : h){
            System.out.println(names);
        }
    }
}

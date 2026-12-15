import java.util.HashSet;

public class Quiz_31 {
    public static void main(String[] args) {
        
        HashSet hs = new HashSet<>(20);

        hs.add(100);
        hs.add('p');
        hs.add('a');
        hs.add("Hello");
        hs.add(200);

        System.out.println(hs);

        for(var data : hs)
            System.out.println(data);
    }
}

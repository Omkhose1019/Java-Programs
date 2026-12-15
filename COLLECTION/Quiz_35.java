import java.util.LinkedHashSet;

public class Quiz_35 {
    public static void main(String[] args) {
        
        LinkedHashSet<String>hs = new LinkedHashSet<>();

        hs.add(new String("Incubators"));
        hs.add(new String("Biencaps"));
        hs.add(new String("Core2Web"));

        LinkedHashSet hs2 = new LinkedHashSet<>();
        hs2.add(new StringBuffer("Incubators"));
        hs2.add(new StringBuffer("Biencaps"));
        hs2.add(new StringBuffer("Core2Web"));

        System.out.println(hs.equals(hs2));


    }
}

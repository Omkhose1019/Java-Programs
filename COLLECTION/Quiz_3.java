import java.util.ArrayList;

public class Quiz_3 {
    public static void main(String[] args) {
        
        ArrayList a = new ArrayList();

        a.add("C");
        a.add("cpp");
        a.add("java");
        a.add("python");
        a.add(0,"os");

        System.out.println(a);
        System.out.println(a.get(2));
    }
}

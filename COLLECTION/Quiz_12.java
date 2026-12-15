import java.util.ArrayList;

public class Quiz_12 {
    public static void main(String[] args) {
        
        ArrayList a = new ArrayList();

        a.add("C");
        a.add("cpp");
        a.add("java");
        a.add("python");
        a.add(0,"os");

        a.add(a.indexOf("python"),"Python ML");     // a.indexOf("python") this method returns 4
        System.out.println(a);
        System.out.println(a.get(2));

        a.clear();
        System.out.println(a);  // []
    }
}

import java.util.*;
public class Quiz_28 extends HashSet{
    public static void main(String[] args) {
        
        Quiz_28 obj = new Quiz_28();
        
        System.out.println(obj.add("One"));
        System.out.println(obj.add("Two"));
        System.out.println(obj.add("Three"));
        System.out.println(obj.add("One"));

        for(var data : obj) {
            System.out.println(data);
        }
    }
}

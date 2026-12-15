import java.util.ArrayList;

public class Quiz_24 extends ArrayList<String> {
    public static void main(String[] args) {
        
        Quiz_24 obj = new Quiz_24();
        ArrayList<String>list = new ArrayList<String>();

        list.add("Python ML");
        list.add("Java Dsa");
        list.add("C dsa");
        list.add("Flutter");
        list.add("ML");

        obj.removeRange(0,2);
        System.out.println(list);

    }
}
        // Runtime-Exception
        // obj is an instance of Quiz_24 ✅
        // But the list you want to modify is list, which is a separate ArrayList<String> object ❌
        // Java sees that removeRange(0,2) is called on obj, which is empty.
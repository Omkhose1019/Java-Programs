import java.util.ArrayList;

public class Quiz_14 extends ArrayList<String>{
    public static void main(String[] args) {
        Quiz_14 list = new Quiz_14();

        list.add("python ml");
        list.add("java dsa");
        list.add("c dsa");
        list.add("flutter");
        list.add("ml");

        ArrayList<String> list1 = new ArrayList<String>();

        list1.add("jypyter");
        list1.add("springbot");
        list1.add("node js");
        list1.add("angular js");

        list1.removeAll(list);
        System.out.println(list);
        System.out.println(list1);

    }
}

// boolean removeAll(Collection<?> c)
// It compares each element of the calling collection with elements in the given collection c.
// If an element matches, it's removed from the calling collection.
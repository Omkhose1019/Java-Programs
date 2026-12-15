import java.util.*;
public class Quiz_4 extends Vector{
    public static void main(String[] args) {
        
        Quiz_4 list = new Quiz_4();

        list.add("Core2Web");
        list.add("Biencaps");
        list.add("Incubators");
        list.add("java Dsa");
        list.add("Incubators");
        list.add("Core2Web");

        Quiz_4 list1 = new Quiz_4();

        list1.add("Biencaps");
        list1.add("Core2Web");
        list1.add("Incubators");

        list.retainAll(list1);      
        // jevadhe list1 madhalya sarakhe list madhe  ahet tyanach thev baki delete

        System.out.println(list);
    }
}

import java.util.*;

public class TreeSetDemo {
    public static void main(String[] args) {
        
        SortedSet st = new TreeSet();
        
        st.add("Kanha");
        st.add("Kabul");
        st.add("om");
        st.add("ram");
        st.add("Aish");
        st.add("aish"); // Lowercase and Uppercase are different here

        System.out.println(st);

    }
}

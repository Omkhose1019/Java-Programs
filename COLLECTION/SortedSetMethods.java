import java.util.*;
public class SortedSetMethods {
    public static void main(String[] args) {
        
        SortedSet st = new TreeSet();
        st.add(30);
        st.add(40);
        st.add(20);
        st.add(10);
        st.add(50);
        st.add(70);
        st.add(60);

        System.out.println(st);

        // first()
        System.out.println(st.first());

        // last()
        System.out.println(st.last());

        // headSet(E)
        System.out.println(st.headSet(50)); // 50 sodun tya adhiche

        // tailSet(E)
        System.out.println(st.tailSet(50));// 50 pasun (tail pan) pudhache

        // subSet(E,E)
        System.out.println(st.subSet(20,70)); // always subsSet means shevtach element -1
    }
}

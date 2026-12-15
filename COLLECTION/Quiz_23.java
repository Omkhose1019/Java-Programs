import java.util.*;
public class Quiz_23 {
    public static void main(String[] args) {
        
        LinkedList<Byte>list = new LinkedList<>();
        list.add((byte)100);
        list.add((byte)200);
        list.add((byte)145);

        System.out.println(list.get(0) + list.get(2));
    }
}

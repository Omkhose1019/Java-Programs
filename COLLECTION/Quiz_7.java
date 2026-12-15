import java.util.ArrayList;

public class Quiz_7 {
    public static void main(String[] args) {
        
        ArrayList i = new ArrayList(5);

        i.add(9);
        i.add(2);
        i.add(8);
        i.add(-2);
        i.add(0);

        System.out.println(i.get(1));   // get(int index)
        System.out.println(i.get(5));

    }
}

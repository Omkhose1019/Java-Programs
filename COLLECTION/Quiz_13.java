import java.util.ArrayList;

public class Quiz_13 {
    static void printFill(ArrayList<StringBuffer> farr){
        System.out.println(farr.get(1));
    }
    public static void main(String[] args) {
        ArrayList<StringBuffer> in = new ArrayList<>(10);
        StringBuffer sb1 = new StringBuffer("Hello");
        StringBuffer sb2 = new StringBuffer("World");
        in.add(sb1);
        in.add(sb2);
        printFill(in);
    }
}

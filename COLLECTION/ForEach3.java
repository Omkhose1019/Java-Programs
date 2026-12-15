import java.util.*;
public class ForEach3 {
    public static void main(String[] args) {

        ArrayList<String> al = new ArrayList<String>();

        al.add("OM");
        al.add("Adi");
        al.add("Aish");
        al.add("OM");
        al.add("OM");
        al.add("Aish");

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String You Want to Find How many Times it Reapeted");
        String str = sc.next();

        int count = 0;
        for (String str1 : al) {
            if (str.equals(str1)) {   
            // if(str == str1) {
        // note : we csn not use == because it checks only reference and return true or false
        // if you take String from scanner class new object will be created
                count++;
            }
        }
        System.out.println(count);
    }
}

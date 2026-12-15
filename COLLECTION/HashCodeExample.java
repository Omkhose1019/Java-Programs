public class HashCodeExample {

    public static void main(String[] args) {
        
        String str1 = "OM";
        String str2 = new String("OM");

        System.out.println(str1.hashCode());
        System.out.println(str2.hashCode());
    }
}
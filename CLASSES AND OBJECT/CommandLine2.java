public class CommandLine2 {
    public static void main(String[] args) {
        
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[0]);
        int sum = a+b;

        System.out.println(sum);

        int x = args[0];        //incompatible types: String cannot be converted to int
        int y = args[1];

        String p = args[0];
        String q = args[1];

        System.out.println(x+y);  // output : 1020 not 30
    }
}

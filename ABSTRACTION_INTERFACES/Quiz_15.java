abstract class Sum {
    abstract int add(int a,int b);
}

public class Quiz_15 {
    public static void main(String[] args) {
        int result = new Sum(){
            int add (int a,int b){
                return a+b;
            }
        }.add(753, 159);
        System.out.println("RESULT : " + result);
    }
}

public class Quiz_10 {
    public static void main(String[] args) {
        
        try{
            throw 5;
        }catch(int i){
            System.out.println("caught" + i);
        }
    }
}

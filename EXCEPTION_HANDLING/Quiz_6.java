class TestDemo extends Exception{

}
public class Quiz_6 {
    public static void main(String[] args) {
        try{
            throw new TestDemo();
        }catch(TestDemo td){
            System.out.println("Caught !!");
        }finally{
            System.out.println("Finally");
        }
    }
}

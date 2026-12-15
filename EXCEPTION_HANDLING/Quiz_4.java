public class Quiz_4 {
    void greet() {
        System.out.println("Good Morning");
    }
    public static void main(String[] args) {
        Quiz_4 obj = new Quiz_4();

        try{
            obj.greet();
            obj = null;
            obj.greet();
            
        }catch(Exception ee){
            System.out.println(Thread.currentThread().getName());

        }finally{
            System.out.println("in finally block");
        }
    }
}

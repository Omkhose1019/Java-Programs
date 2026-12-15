abstract class grandparent {
    final static int number = 987654321;
    public abstract void m1();

}
public class Quiz_7 extends grandparent{
    public void m1(){
        System.out.println("method 1");
        System.out.println(grandparent.number);
    }
    public static void main(String[] args) {
        grandparent obj = new Quiz_7();
        obj.m1();
    }
}

// output :
// method 1
// 987654321

class Outerclass {
    int x = 10;

    class Innerclass {
        int y = 20;
    }
}

public class Quiz_1 {
    public static void main(String[] args) {
        
        Outerclass obj = new Outerclass();
        Outerclass.Innerclass obj1 = obj.new Innerclass();
        System.out.println(obj.x + obj1.y);
        // 10+20 = 30  we can write like this
    }
}

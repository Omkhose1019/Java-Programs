class Outer {
    int x = 10;
    Object Fun() {
        return new String("hi...");
    }
}
public class Quiz8 {
    public static void main(String[] args) {
        Outer obj = new Outer(){
      
            int x = 20;
             String Fun() {
                return new String("Hey...");
             }
        };

        System.out.println(obj.Fun());

        // we can write only those methods inside the sop which have return value something
        // like : printStackTrace(); method returns void hence we canot write inside the sop 
    }
}

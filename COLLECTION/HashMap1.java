import java.util.HashMap;
import java.util.Map;
class Metro {
    int data ;

    Metro(int data){
        this.data = data;
    }
    public String toString() {

        return data + "";
    }
}
public class HashMap1 {
    public static void main(String[] args) {

        Map<Metro,String> map = new HashMap<>();

        Metro obj1 = new Metro(16);
        Metro obj2 = new Metro(32);
        Metro obj3 = new Metro(48);

        // here internal call to Metro.hashCode() for put in hashtable
        // like other call Integer.hasCode() if we put 10

        map.put(obj1 , "First");
        map.put(obj2 , "Second");
        map.put(obj3 , "Third");

        System.out.println(map);
    }
}
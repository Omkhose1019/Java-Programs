// return value does not matter in case of overloading 

class KHOSE {
   
     int Game(int x) {
        System.out.println();
        return 'c';
        // Demotion wale valid
    }

     String  Game(int x,int y) {
        System.out.println();
        return "OM";
    }

     Boolean Game(int x,float f) {
        System.out.println();
        return true;
    }
}
public class Overloading_2 {
    public static void main(String[] args) {
       
        KHOSE obj = new KHOSE();
        obj.Game('A');
        obj.Game(10,20);
        obj.Game(50, 70f);
    }
}

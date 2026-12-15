// Constructor con not be static or Final

class Yamal{
    
    static Yamal() {
        System.out.println("Yamal Constructor");
    }
    // error: modifier static not allowed here
    // static Yamal() {
    //        ^
}

class Pedri{
    final Pedri() {
        System.out.println("Pedri constru");
    }
    // error: modifier final not allowed here
    // final Pedri() {
    //       ^

}
public class Constructor2 {
    public static void main(String[] args) {
        
    }
}

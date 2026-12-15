// e d c b a 
// e d c b a
// e d c b a
// e d c b a
// e d c b a


public class pattern34 {
    public static void main(String[] args) {
        
        int row = 5;
        for(int i = 0;i<row;i++) {
            char ch = (char)(96+(row));
            for(int j = 0;j<row;j++) {

                System.out.print(ch--+" ");
            }
            System.out.println();
        }
    }
}

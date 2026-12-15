
// A
// C E
// G I K
// M O Q S


public class pattern25 {
    public static void main(String[] args) {
        
        char ch = 'A';
        for(int i = 0;i<=3;i++){
            for(int j = 0;j<=i;j++){

                System.out.print(ch++ + " ");
                ch+=1;
            }
            System.out.println();
        }
    }
}
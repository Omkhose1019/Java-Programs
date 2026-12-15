// A 
// B B
// C C C
// D D D D


public class pattern24 {
    public static void main(String[] args) {
        
        char ch = 'A';
        for(int i= 0;i<=3;i++){
            for(int j =0;j<=i;j++){

                System.out.print(ch + " ");
                // if you want to increase every time increament write here 
            }
            System.out.println();
            ch+=1;
            // if you want to increase from next row then write here
        }
    }
}

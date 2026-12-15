public class pattern18 {
    public static void main(String[] args) {

        char ch = 'A';
        char ch1 = 'a';
        for (int i = 0; i <= 3; i++) {
            for (int j = 0; j < 3; j++) {
                
                // row 1 and row 2
                if (i == 0) {
                    System.out.print(ch+++ " ");
                }else if(i == 1){
                    System.out.print(--ch+ " ");
                }
                else if(i==2){
                    System.out.print(ch1+++" ");
                }else{
                    System.out.print(--ch1+" ");
                }
            }
            System.out.println();
        }
    }
}

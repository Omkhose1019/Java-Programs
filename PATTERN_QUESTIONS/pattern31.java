// 1 2 3 4 5
// 1 2 3 4 
// 1 2 3 
// 1 2 
// 1


public class pattern31 {
    public static void main(String[] args) {
        
        int num = 1;
        for(int i = 4;i>=0;i--){
            for(int j = 0;j<=i;j++){

                System.out.print(num++ +" ");
            }
            System.out.println();
            num = 1;
        }
    }
}

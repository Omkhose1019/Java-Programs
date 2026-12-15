//  1 2 3 
//  4 5 6 
//  1 2 3
//  4 5 6 

public class pattern7 {
    public static void main(String[] args) {
        
        int num = 4;
        for(int i = 1;i<=4;i++){
            for(int j = 1;j<=3;j++){
                if(i % 2 != 0){
                System.out.print(j+" ");
                }
                else {
                    System.out.print(num+++" ");
                }
            }
            System.out.println();
            num = 4;               // because in 4th row we want 4 5 6 
        }
    }
}

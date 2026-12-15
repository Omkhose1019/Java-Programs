// 1 
// 2 2
// 3 3 3
// 4 4 4 4
// 5 5 5 5 5

public class pattern21 {
    public static void main(String[] args) {
        
        int num = 0;
        for(int i =0;i<=4;i++){
            for(int j = 0;j<=i;j++){

                System.out.print(num +" ");
            }
            System.out.println();
            num +=1;
        }
    }
}


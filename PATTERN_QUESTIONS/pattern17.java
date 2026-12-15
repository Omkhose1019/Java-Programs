// A B C 
// A B C
// a b c
// a b c

public class pattern17 {
    public static void main(String[] args) {
        
        for(int i = 0;i<=3;i++){
            int count = 0;
            for(int j=0;j<3;j++){

                if(i == 0 || i== 1){
                    System.out.print((char)('A'+count)+" ");
                    count++;
                }else{
                    System.out.print((char)('a'+count)+" ");
                    count++;
                }
            }
            System.out.println();
        }
        
    }
    
}

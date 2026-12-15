// A B C 
// a b c  
// a b c  
// A B C 

public class pattern15 {
    public static void main(String[] args) {
        
        for(int i = 0;i<=3;i++){
            int count = 0;
            for(int j = 0;j<3;j++){
                
                if(i==1 || i==2){
                    System.out.print((char)('a'+count)+" ");
                    count++;
                }
                else{
                    System.out.print((char)('A'+count)+" ");
                    count++;
                }
            }
            System.out.println();
        }


    }
}

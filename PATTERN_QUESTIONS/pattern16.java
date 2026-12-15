// A B C 
// d e f
// g h i
// J K L

public class pattern16 {
    public static void main(String[] args) {
        
        int count = 0;
        for(int i = 0;i<=3;i++){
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
        System.out.println(count);          // 12 
    }
}

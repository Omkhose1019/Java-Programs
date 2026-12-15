// A C E 
// G I K
// M O Q

public class pattern13 {
    public static void main(String[] args) {
        
      char ch = 'A';
      int count = 0;
      for(int i = 0;i<3;i++){
        for(int j= 0;j<3;j++){

             System.out.print(ch+++" ");
             ch+=1;

        }
        System.out.println();
      }  
    }
}
